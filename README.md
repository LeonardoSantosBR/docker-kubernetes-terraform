# Library API on Kubernetes with Docker and Terraform

A hands-on study project that runs a Spring Boot REST API (a simple books CRUD) and its PostgreSQL database on a local Kubernetes cluster, with the infrastructure managed as code.

The goal is to show how the three tools fit together:

- **Docker** packages the application into an image.
- **Kubernetes** runs and supervises the workloads (API and database).
- **Terraform** declares and manages the Kubernetes resources, making the repository the single source of truth.

## Architecture

```
 mvn package ──► docker build ──► kind load ──► terraform apply
   (.jar)         (image)        (local cluster)   (K8s resources)

                  ┌────────────── namespace: library ──────────────┐
 localhost:8081   │                                                │
   (port-forward) │  Service library-api ──► Deployment (2 pods)   │
        ───────►  │         :8080              Spring Boot         │
                  │                                │               │
                  │                                ▼  JDBC         │
                  │  Service postgres (headless) ──► StatefulSet   │
                  │         :5432                  Postgres 16 + PVC│
                  └────────────────────────────────────────────────┘
```

## Tech stack

- Java 21, Spring Boot, Spring Data JPA
- PostgreSQL 16
- Flyway (database migrations)
- Docker
- Kubernetes (kind)
- Terraform (`hashicorp/kubernetes` provider)

## Repository structure

```
.
├── Dockerfile              # Image for the API
├── docker-compose.yml      # Local Postgres for development
├── k8s/                    # Step 1: plain Kubernetes manifests (kept as reference)
├── terraform/              # Step 2: the same resources, managed by Terraform
│   ├── main.tf
│   ├── variables.tf
│   └── terraform.tfvars.example
└── src/                    # Spring Boot application
```

> The `k8s/` folder was the first iteration, applied with `kubectl apply`. It was later replaced by Terraform, which is now the source of truth. Do not apply both at the same time.

## Prerequisites

- [Docker](https://docs.docker.com/get-docker/)
- [kind](https://kind.sigs.k8s.io/)
- [kubectl](https://kubernetes.io/docs/tasks/tools/)
- [Terraform](https://developer.hashicorp.com/terraform/install)
- JDK 21 (the Maven wrapper is included in the project)

Quick check:

```bash
docker --version
kind --version
kubectl version --client
terraform --version
```

## Getting started

### 1. Build the application and the image

```bash
./mvnw clean package -DskipTests
docker build -t library-api:1.0 .
```

### 2. Create the cluster and load the image

kind runs its own container runtime, so it cannot see images from your local Docker. The image must be loaded into the cluster.

```bash
kind create cluster --name library
kind load docker-image library-api:1.0 --name library
kubectl get nodes
```

### 3. Configure Terraform variables

```bash
cd terraform
cp terraform.tfvars.example terraform.tfvars
```

Edit `terraform.tfvars` and set your own values:

```hcl
db_password = "change-me"
api_image   = "library-api:1.0"
```

> `terraform.tfvars` and the state files contain the database password in plain text. They are listed in `.gitignore` and must never be committed.

### 4. Provision everything

```bash
terraform init
terraform plan
terraform apply
```

This creates the `library` namespace, the Postgres Secret, the Postgres StatefulSet and headless Service, and the API Deployment (2 replicas) and Service.

```bash
kubectl get pods -n library
```

Wait until `postgres-0` and both `library-api-*` pods are `1/1 Running`.

### 5. Test the API

```bash
kubectl port-forward -n library svc/library-api 8081:8080
```

In another terminal:

```bash
curl http://localhost:8081/books
```

An empty list (`[]`) with HTTP 200 means the API reached the database and the Flyway migrations ran.

> The local port (`8081`) is only defined in the `port-forward` command. `port-forward` is a debugging tool, not part of the infrastructure, and it must be reopened whenever the pods are recreated.

## Releasing a new version

1. If the database changed, add a **new** Flyway migration (for example `V2__create_<table>.sql`). Never edit a migration that has already been applied.
2. Build and load the new image with a new tag:

   ```bash
   ./mvnw clean package -DskipTests
   docker build -t library-api:2.0 .
   kind load docker-image library-api:2.0 --name library
   ```

3. Update `api_image` in `terraform.tfvars` and apply:

   ```bash
   cd terraform
   terraform plan
   terraform apply
   kubectl rollout status deploy/library-api -n library
   ```

Terraform performs a rolling update: new pods start before the old ones are terminated. Using a new tag for every build (instead of reusing one) is what makes Kubernetes detect the change, and it keeps rollbacks simple.

## Design notes

- **Secrets:** the database credentials live in a Kubernetes Secret created by Terraform. The API reads them through `secretKeyRef`, so the password is not duplicated in the Deployment.
- **Service discovery:** the API reaches the database through the DNS name `postgres`, which works because both are in the same namespace.
- **Stateful workload:** Postgres runs as a StatefulSet with a `volumeClaimTemplate`, so its data survives pod restarts.
- **Configuration per environment:** the same image is configured through environment variables. For example, Flyway is enabled in the cluster with `SPRING_FLYWAY_ENABLED=true`, overriding the value in `application.properties` without rebuilding the image.
- **Scaling:** the API runs with 2 replicas for availability and zero-downtime deployments. Postgres runs with a single replica on purpose, since scaling a database requires real replication, not just more pods.

## Cleaning up

```bash
cd terraform
terraform destroy
kind delete cluster --name library
```

## Troubleshooting

| Symptom                                         | Likely cause                                                               |
| ----------------------------------------------- | -------------------------------------------------------------------------- |
| `ErrImagePull` / `ImagePullBackOff`             | The image was not loaded into kind (`kind load docker-image ...`)          |
| HTTP 500 with `relation "books" does not exist` | Flyway is disabled, so the migrations did not run                          |
| `unable to listen on port 8080` (Windows)       | Port in use or reserved by Windows; use another local port, such as `8081` |
| `CrashLoopBackOff`                              | Check `kubectl logs <pod> -n library`                                      |

## Next steps

- Add `liveness` and `readiness` probes
- Add resource `requests` and `limits`
- Publish the image to a registry (GHCR) instead of `kind load`
- Expose the API through an Ingress
- Automate build, `terraform plan` and `terraform apply` with GitHub Actions
- Deploy to a managed cluster (EKS, GKE or AKS) and use a managed database

variable "db_password" {
  type      = string
  sensitive = true
}

variable "api_image" {
  type    = string
  default = "library-api:5.0"
}
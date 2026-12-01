CREATE TABLE libraries (
    id         UUID          DEFAULT gen_random_uuid() PRIMARY KEY,
    name       VARCHAR (150) NOT NULL,
    type       VARCHAR (150),
    location   VARCHAR (150) NOT NULL,
    phone      VARCHAR (150),
    created_at TIMESTAMPTZ   DEFAULT now() NOT NULL,
    updated_at TIMESTAMPTZ   DEFAULT now() NOT NULL,
    deleted_at TIMESTAMPTZ  
);
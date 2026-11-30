CREATE TABLE books (
    id         UUID          DEFAULT gen_random_uuid() PRIMARY KEY,
    name       VARCHAR (150) NOT NULL,
    author     VARCHAR (150) NOT NULL,
    is_rent    BOOLEAN       DEFAULT (FALSE),
    created_at TIMESTAMPTZ   DEFAULT now() NOT NULL,
    updated_at TIMESTAMPTZ   DEFAULT now() NOT NULL,
    deleted_at TIMESTAMPTZ  
);

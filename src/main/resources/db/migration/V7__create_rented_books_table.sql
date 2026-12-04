CREATE TABLE rented_books (
    id          UUID            DEFAULT gen_random_uuid() PRIMARY KEY,
    book_id     UUID            NOT NULL,
    library_id  UUID            NOT NULL,
    owner_cpf   VARCHAR (11)    NOT NULL,
    rented_at   TIMESTAMPTZ     DEFAULT now() NOT NULL,
    due_at      TIMESTAMPTZ     NOT NULL,
    returned_at TIMESTAMPTZ    ,
    status      VARCHAR (20)    DEFAULT 'RENTED' NOT NULL,
    price       DECIMAL (10, 2),
    created_at  TIMESTAMPTZ     DEFAULT now() NOT NULL,
    updated_at  TIMESTAMPTZ     DEFAULT now() NOT NULL,
    CONSTRAINT fk_rented_books_book FOREIGN KEY (book_id) REFERENCES books (id),
    CONSTRAINT fk_rented_books_library FOREIGN KEY (library_id) REFERENCES libraries (id),
    CONSTRAINT chk_rented_books_due_date CHECK (due_at >= rented_at),
    CONSTRAINT chk_rented_books_returned_date CHECK (returned_at IS NULL
                                                     OR returned_at >= rented_at)
);

CREATE INDEX idx_rented_books_owner_cpf
    ON rented_books(owner_cpf);

CREATE INDEX idx_rented_books_library_id
    ON rented_books(library_id);

CREATE INDEX idx_rented_books_book_id
    ON rented_books(book_id);

CREATE INDEX idx_rented_books_status
    ON rented_books(status);
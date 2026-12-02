CREATE TABLE library_books (
    id          UUID        DEFAULT gen_random_uuid() PRIMARY KEY,
    library_id  UUID        NOT NULL,
    book_id     UUID        NOT NULL,
    quantity    INTEGER     NOT NULL DEFAULT 0,
    is_rent     BOOLEAN     NOT NULL DEFAULT FALSE,
    created_at  TIMESTAMPTZ DEFAULT now() NOT NULL,
    updated_at  TIMESTAMPTZ DEFAULT now() NOT NULL,
    CONSTRAINT fk_library_books_library
        FOREIGN KEY (library_id) REFERENCES libraries (id),
    CONSTRAINT fk_library_books_book
        FOREIGN KEY (book_id) REFERENCES books (id),
    CONSTRAINT uq_library_books_library_book
        UNIQUE (library_id, book_id),
    CONSTRAINT chk_library_books_quantity
        CHECK (quantity >= 0)
);

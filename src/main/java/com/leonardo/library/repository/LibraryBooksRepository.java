package com.leonardo.library.repository;

import com.leonardo.library.entity.LibraryBooksEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface LibraryBooksRepository extends JpaRepository<LibraryBooksEntity, UUID> {
    boolean existsByLibraryIdAndBookId(UUID l, UUID b);
}

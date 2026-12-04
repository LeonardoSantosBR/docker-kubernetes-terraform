package com.leonardo.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.leonardo.library.entity.BooksEntity;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface BooksRepository extends JpaRepository<BooksEntity, UUID> {
    List<BooksEntity> findAllByDeletedAtIsNull();

    Optional<BooksEntity> findByIdAndDeletedAtIsNull(UUID id);
}

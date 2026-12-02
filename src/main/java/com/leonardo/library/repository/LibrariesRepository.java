package com.leonardo.library.repository;

import com.leonardo.library.entity.LibrariesEntity;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface LibrariesRepository extends JpaRepository<LibrariesEntity, UUID> {
    List<LibrariesEntity> findAllByDeletedAtIsNull();

    Optional<LibrariesEntity> findByIdAndDeletedAtIsNull(UUID id);
}

package com.leonardo.library.repository;

import com.leonardo.library.entity.RentedBooksEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface RentedBooksRepository extends JpaRepository<RentedBooksEntity, UUID> {
}

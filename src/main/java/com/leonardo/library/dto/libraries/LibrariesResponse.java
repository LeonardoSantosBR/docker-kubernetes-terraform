package com.leonardo.library.dto.libraries;

import com.leonardo.library.entity.LibrariesEntity;
import java.time.OffsetDateTime;
import java.util.UUID;

public record LibrariesResponse(
        UUID id,
        String name,
        String type,
        String location,
        String phone,
        OffsetDateTime createdAt,
        OffsetDateTime updatedAt) {
    public static LibrariesResponse from(LibrariesEntity library) {
        return new LibrariesResponse(library.getId(), library.getName(), library.getType(), library.getLocation(),
                library.getPhone(),
                library.getCreatedAt(), library.getUpdatedAt());
    }
}

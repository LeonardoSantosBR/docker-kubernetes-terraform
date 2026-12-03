package com.leonardo.library.service;

import com.leonardo.library.dto.libraries.LibrariesRequest;
import com.leonardo.library.dto.libraries.LibrariesResponse;
import com.leonardo.library.entity.LibrariesEntity;
import com.leonardo.library.exception.ResourceNotFoundException;
import com.leonardo.library.repository.LibrariesRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;

@Service
public class LibrariesService {
    private final LibrariesRepository librariesRepository;

    public LibrariesService(LibrariesRepository librariesRepository) {
        this.librariesRepository = librariesRepository;
    }

    @Transactional
    public LibrariesResponse create(LibrariesRequest r) {
        validate(r);
        return LibrariesResponse
                .from(librariesRepository.save(new LibrariesEntity(r.name(), r.type(), r.location(), r.phone())));
    }

    @Transactional(readOnly = true)
    public List<LibrariesResponse> findAll() {
        return librariesRepository.findAllByDeletedAtIsNull().stream().map(LibrariesResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public LibrariesResponse findById(UUID id) {
        return LibrariesResponse.from(getLibrary(id));
    }

    @Transactional
    public LibrariesResponse update(UUID id, LibrariesRequest r) {
        validate(r);
        LibrariesEntity e = getLibrary(id);
        e.update(r.name(), r.type(), r.location(), r.phone());
        return LibrariesResponse.from(e);
    }

    @Transactional
    public void delete(UUID id) {
        getLibrary(id).delete();
    }

    private LibrariesEntity getLibrary(UUID id) {
        return librariesRepository.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new ResourceNotFoundException("Library not found: " + id));
    }

    private void validate(LibrariesRequest r) {
        if (r == null || r.name() == null || r.name().isBlank() || r.location() == null || r.location().isBlank())
            throw new IllegalArgumentException("Name and location are required.");
    }
}
package com.duoc.rinconsur_backend.controller;

import com.duoc.rinconsur_backend.model.AccessRecord;
import com.duoc.rinconsur_backend.service.AccessRecordService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/accesos/registros")
@CrossOrigin(origins = "*")
public class AccessRecordController {

    private final AccessRecordService service;

    public AccessRecordController(AccessRecordService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<AccessRecord>> getAll() {
        return ResponseEntity.ok(service.getAllRecords());
    }

    @GetMapping("/acceso/{accessId}")
    public ResponseEntity<List<AccessRecord>> getByAccess(@PathVariable Integer accessId) {
        return ResponseEntity.ok(service.getRecordsByAccess(accessId));
    }

    @PostMapping
    public ResponseEntity<AccessRecord> create(@Valid @RequestBody AccessRecord record) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createRecord(record));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AccessRecord> update(@PathVariable Long id, @Valid @RequestBody AccessRecord record) {
        try {
            return ResponseEntity.ok(service.updateRecord(id, record));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            service.deleteRecord(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
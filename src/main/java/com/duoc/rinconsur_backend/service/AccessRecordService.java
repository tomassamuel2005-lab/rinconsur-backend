package com.duoc.rinconsur_backend.service;

import com.duoc.rinconsur_backend.model.AccessRecord;
import com.duoc.rinconsur_backend.repository.AccessRecordRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AccessRecordService {

    private final AccessRecordRepository repository;

    public AccessRecordService(AccessRecordRepository repository) {
        this.repository = repository;
    }

    public List<AccessRecord> getAllRecords() {
        return repository.findAllByOrderByTimestampDesc();
    }

    public List<AccessRecord> getRecordsByAccess(Integer accessId) {
        return repository.findByAccessIdOrderByTimestampDesc(accessId);
    }

    public AccessRecord createRecord(AccessRecord record) {
        return repository.save(record);
    }

    public AccessRecord updateRecord(Long id, AccessRecord updated) {
        AccessRecord existing = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Registro no encontrado con ID: " + id));
        existing.setAccessId(updated.getAccessId());
        existing.setClientType(updated.getClientType());
        existing.setAgeRange(updated.getAgeRange());
        existing.setTimestamp(updated.getTimestamp());
        if (updated.getFormattedDate() != null) {
            existing.setFormattedDate(updated.getFormattedDate());
        }
        return repository.save(existing);
    }

    public void deleteRecord(Long id) {
        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("Registro no encontrado con ID: " + id);
        }
        repository.deleteById(id);
    }
}
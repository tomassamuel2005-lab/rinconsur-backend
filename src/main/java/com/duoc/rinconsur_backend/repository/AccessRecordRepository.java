package com.duoc.rinconsur_backend.repository;

import com.duoc.rinconsur_backend.model.AccessRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AccessRecordRepository extends JpaRepository<AccessRecord, Long> {
    List<AccessRecord> findAllByOrderByTimestampDesc();
    List<AccessRecord> findByAccessIdOrderByTimestampDesc(Integer accessId);
}
package com.duoc.rinconsur_backend.config;

import com.duoc.rinconsur_backend.model.AccessRecord;
import com.duoc.rinconsur_backend.model.User;
import com.duoc.rinconsur_backend.repository.AccessRecordRepository;
import com.duoc.rinconsur_backend.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final AccessRecordRepository recordRepository;

    public DataInitializer(UserRepository userRepository, AccessRecordRepository recordRepository) {
        this.userRepository = userRepository;
        this.recordRepository = recordRepository;
    }

    @Override
    public void run(String... args) {
        if (userRepository.count() == 0) {
            userRepository.save(new User(null, "Operador Rincón Sur", "operador@rinconsur.cl", "123456", null));
        }

        if (recordRepository.count() == 0) {
            long now = System.currentTimeMillis();
            recordRepository.saveAll(List.of(
                new AccessRecord(null, 1, "TRANSITO", "26-40", now - 300000, "Hoy 10:15"),
                new AccessRecord(null, 1, "TRANSITO", "18-25", now - 240000, "Hoy 10:25"),
                new AccessRecord(null, 1, "COMPRA",   "40+",   now - 180000, "Hoy 10:35"),
                new AccessRecord(null, 2, "TRANSITO", "26-40", now - 120000, "Hoy 10:45"),
                new AccessRecord(null, 2, "COMPRA",   "26-40", now - 90000,  "Hoy 10:55"),
                new AccessRecord(null, 3, "TRANSITO", "18-25", now - 60000,  "Hoy 11:05"),
                new AccessRecord(null, 4, "COMPRA",   "40+",   now - 30000,  "Hoy 11:15")
            ));
        }
    }
}
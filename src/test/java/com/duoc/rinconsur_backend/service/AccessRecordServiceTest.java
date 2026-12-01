package com.duoc.rinconsur_backend.service;

import com.duoc.rinconsur_backend.model.AccessRecord;
import com.duoc.rinconsur_backend.repository.AccessRecordRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AccessRecordServiceTest {

    @Mock
    private AccessRecordRepository repository;

    @InjectMocks
    private AccessRecordService service;

    @Test
    void createRecord_savesAndReturnsRecord() {
        AccessRecord input = new AccessRecord(null, 1, "TRANSITO", "26-40", 1732800000L, "Hoy 10:15");
        AccessRecord saved = new AccessRecord(10L, 1, "TRANSITO", "26-40", 1732800000L, "Hoy 10:15");
        when(repository.save(input)).thenReturn(saved);

        AccessRecord result = service.createRecord(input);

        assertEquals(10L, result.getId());
        assertEquals("TRANSITO", result.getClientType());
        verify(repository, times(1)).save(input);
    }

    @Test
    void getAllRecords_returnsOrderedList() {
        List<AccessRecord> mockList = List.of(
                new AccessRecord(1L, 2, "COMPRA", "40+", 1732800500L, "Hoy 10:20")
        );
        when(repository.findAllByOrderByTimestampDesc()).thenReturn(mockList);

        List<AccessRecord> result = service.getAllRecords();

        assertEquals(1, result.size());
        assertEquals(2, result.get(0).getAccessId());
    }

    @Test
    void getRecordsByAccess_returnsFilteredList() {
        List<AccessRecord> mockList = List.of(
                new AccessRecord(2L, 3, "TRANSITO", "18-25", 1732800600L, "Hoy 10:30")
        );
        when(repository.findByAccessIdOrderByTimestampDesc(3)).thenReturn(mockList);

        List<AccessRecord> result = service.getRecordsByAccess(3);

        assertEquals(1, result.size());
        assertEquals("18-25", result.get(0).getAgeRange());
    }

    @Test
    void updateRecord_updatesExistingFields() {
        AccessRecord existing = new AccessRecord(1L, 1, "TRANSITO", "18-25", 1000L, "Hoy");
        AccessRecord changes = new AccessRecord(1L, 1, "COMPRA", "26-40", 2000L, "Hoy");

        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.save(any(AccessRecord.class))).thenAnswer(inv -> inv.getArgument(0));

        AccessRecord updated = service.updateRecord(1L, changes);

        assertEquals("COMPRA", updated.getClientType());
        assertEquals("26-40", updated.getAgeRange());
    }

    @Test
    void deleteRecord_whenExists_deletesSuccessfully() {
        when(repository.existsById(1L)).thenReturn(true);

        service.deleteRecord(1L);

        verify(repository, times(1)).deleteById(1L);
    }

    @Test
    void deleteRecord_whenMissing_throwsException() {
        when(repository.existsById(99L)).thenReturn(false);

        assertThrows(IllegalArgumentException.class, () -> service.deleteRecord(99L));
        verify(repository, never()).deleteById(any());
    }
}
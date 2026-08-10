package com.cms.service;

import com.cms.dto.request.IncidentHistoryReqDto;
import com.cms.dto.response.IncidentHistoryResDto;
import com.cms.model.Incident;
import com.cms.model.IncidentHistory;
import com.cms.repository.IncidentHistoryRepository;
import com.cms.repository.IncidentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
 public class IncidentHistoryServiceTest {

    @Mock
    private IncidentHistoryRepository incidentHistoryRepository;

    @Mock
    private IncidentRepository incidentRepository;

    @InjectMocks
    private IncidentHistoryService incidentHistoryService;

    @Test
    void addTest() {

        Incident incident = new Incident();
        incident.setIncidentId(1);

        IncidentHistory history = new IncidentHistory();
        history.setIncident(incident);

        when(incidentHistoryRepository.save(any()))
                .thenReturn(history);

        IncidentHistoryReqDto dto =
                new IncidentHistoryReqDto(
                        "OPEN",
                        "IN_PROGRESS",
                        "Updated",
                        1
                );

        when(incidentRepository.fetchById(1))
                .thenReturn(Optional.of(incident));

        when(incidentHistoryRepository.save(any(IncidentHistory.class)))
                .thenReturn(history);

        IncidentHistoryResDto result =
                incidentHistoryService.add(dto);

        assertNotNull(result);

        verify(incidentRepository).fetchById(1);
        verify(incidentHistoryRepository)
                .save(any(IncidentHistory.class));
    }

    @Test
    void addTestInvalidIncidentId() {

        IncidentHistoryReqDto dto =
                new IncidentHistoryReqDto(
                        "OPEN",
                        "CLOSED",
                        "Done",
                        100
                );

        when(incidentRepository.fetchById(100))
                .thenReturn(Optional.empty());

        RuntimeException ex =
                assertThrows(
                        RuntimeException.class,
                        () -> incidentHistoryService.add(dto)
                );

        assertEquals(
                "Invalid Incident Id",
                ex.getMessage()
        );
    }
    @Test
    void getAllTest() {

        Incident incident = new Incident();
        incident.setIncidentId(1);
        incident.setTitle("Network Issue");

        IncidentHistory h1 = new IncidentHistory();
        h1.setIncident(incident);

        IncidentHistory h2 = new IncidentHistory();
        h2.setIncident(incident);

        Page<IncidentHistory> page =
                new PageImpl<>(List.of(h1, h2));

        when(incidentHistoryRepository.fetchAll(any(Pageable.class)))
                .thenReturn(page);

        List<IncidentHistoryResDto> result =
                incidentHistoryService.getAll(0, 10);

        assertEquals(2, result.size());

        verify(incidentHistoryRepository)
                .fetchAll(any(Pageable.class));
    }
    @Test
    void getByIdTest() {

        Incident incident = new Incident();
        incident.setIncidentId(1);
        incident.setTitle("Network Issue");

        IncidentHistory history = new IncidentHistory();
        history.setIncident(incident);

        when(incidentHistoryRepository.fetchById(1))
                .thenReturn(Optional.of(history));

        IncidentHistoryResDto result =
                incidentHistoryService.getById(1);

        assertNotNull(result);
    }

    @Test
    void getByIdInvalidIdTest() {

        when(incidentHistoryRepository.fetchById(99))
                .thenReturn(Optional.empty());

        RuntimeException ex =
                assertThrows(
                        RuntimeException.class,
                        () -> incidentHistoryService.getById(99)
                );

        assertEquals(
                "Invalid History Id",
                ex.getMessage()
        );
    }

    @Test
    void updateTest() {

        IncidentHistory history = new IncidentHistory();

        Incident incident = new Incident();
        incident.setIncidentId(1);

        IncidentHistoryReqDto dto =
                new IncidentHistoryReqDto(
                        "OPEN",
                        "CLOSED",
                        "Resolved",
                        1
                );

        when(incidentHistoryRepository.fetchById(1))
                .thenReturn(Optional.of(history));

        when(incidentRepository.fetchById(1))
                .thenReturn(Optional.of(incident));

        incidentHistoryService.update(1, dto);

        verify(incidentHistoryRepository)
                .fetchById(1);

        verify(incidentRepository)
                .fetchById(1);

        verify(incidentHistoryRepository)
                .save(history);
    }

    @Test
    void updateTestInvalidHistoryId() {

        IncidentHistoryReqDto dto =
                new IncidentHistoryReqDto(
                        "OPEN",
                        "CLOSED",
                        "Done",
                        1
                );

        when(incidentHistoryRepository.fetchById(99))
                .thenReturn(Optional.empty());

        assertThrows(
                RuntimeException.class,
                () -> incidentHistoryService.update(99, dto)
        );
    }

    @Test
    void deleteTest() {

        IncidentHistory history = new IncidentHistory();

        when(incidentHistoryRepository.fetchById(1))
                .thenReturn(Optional.of(history));

        incidentHistoryService.delete(1);

        verify(incidentHistoryRepository)
                .fetchById(1);

        verify(incidentHistoryRepository)
                .delete(history);
    }

    @Test
    void deleteTestInvalidId() {

        when(incidentHistoryRepository.fetchById(99))
                .thenReturn(Optional.empty());

        assertThrows(
                RuntimeException.class,
                () -> incidentHistoryService.delete(99)
        );
    }


}
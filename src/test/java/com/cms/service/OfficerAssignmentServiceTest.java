package com.cms.service;

import com.cms.dto.request.OfficerAssignmentReqDto;
import com.cms.dto.request.OfficerReAssignDto;
import com.cms.enums.IncidentStatus;
import com.cms.exception.ResourceNotFoundException;
import com.cms.model.Incident;
import com.cms.model.Officer;
import com.cms.model.OfficerAssignment;
import com.cms.model.StationHead;
import com.cms.repository.IncidentRepository;
import com.cms.repository.OfficerAssignmentRepository;
import com.cms.repository.OfficerRepository;
import com.cms.repository.StationHeadRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.Assertions;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class OfficerAssignmentServiceTest {


    @InjectMocks
    private OfficerAssignmentService officerAssignmentService;

    @Mock
    private OfficerAssignmentRepository officerAssignmentRepository;

    @Mock
    private IncidentRepository incidentRepository;

    @Mock
    private OfficerRepository officerRepository;

    @Mock
    private StationHeadRepository stationHeadRepository;

    private Incident incident;
    private Officer officer;
    private Officer newOfficer;
    private StationHead stationHead;
    private OfficerAssignment assignment;

    @BeforeEach
    public void init() {

        stationHead = new StationHead();
        stationHead.setStationHeadId(1);

        incident = new Incident();
        incident.setIncidentId(1);
        incident.setTitle("Robbery");
        incident.setStatus(IncidentStatus.PENDING);
        incident.setStationHead(stationHead);

        officer = new Officer();
        officer.setOfficerId(1);
        officer.setBadgeNo("OF001");

        newOfficer = new Officer();
        newOfficer.setOfficerId(2);
        newOfficer.setBadgeNo("OF002");

        assignment = new OfficerAssignment();
        assignment.setAssignmentId(1);
        assignment.setRemarks("Assigned");
        assignment.setIncident(incident);
        assignment.setOfficer(officer);
        assignment.setStationHead(stationHead);
    }

    @Test
    public void addTest() {

        OfficerAssignmentReqDto dto =
                new OfficerAssignmentReqDto(
                        "Initial Assignment",
                        1,
                        1,
                        1
                );

        when(incidentRepository.fetchById(1))
                .thenReturn(Optional.of(incident));

        when(officerRepository.fetchById(1))
                .thenReturn(Optional.of(officer));

        when(stationHeadRepository.fetchById(1))
                .thenReturn(Optional.of(stationHead));

        when(officerAssignmentRepository.existsByIncidentId(1))
                .thenReturn(false);

        when(officerAssignmentRepository.save(any(OfficerAssignment.class)))
                .thenReturn(assignment);

        officerAssignmentService.add(dto);

        ArgumentCaptor<OfficerAssignment> captor =
                ArgumentCaptor.forClass(OfficerAssignment.class);

        verify(officerAssignmentRepository,
                times(1))
                .save(captor.capture());

        Assertions.assertEquals(
                dto.remarks(),
                captor.getValue().getRemarks()
        );
    }

    @Test
    public void getAllTest(){

        int page = 0;
        int size = 2;

        Pageable pageable =
                PageRequest.of(page,size);

        Page<OfficerAssignment> pageAssignment =
                new PageImpl<>(List.of(assignment));

        when(officerAssignmentRepository.fetchAll(pageable))
                .thenReturn(pageAssignment);

        Assertions.assertEquals(
                1,
                officerAssignmentService.getAll(page,size).size()
        );

        verify(officerAssignmentRepository,
                times(1))
                .fetchAll(pageable);
    }
    @Test
    public void addTestInvalidOfficer(){

        OfficerAssignmentReqDto dto =
                new OfficerAssignmentReqDto(
                        "Initial Assignment",
                        1,
                        99,
                        1
                );

        when(incidentRepository.fetchById(1))
                .thenReturn(Optional.of(incident));

        when(officerRepository.fetchById(99))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Invalid Officer Id",
                Assertions.assertThrows(
                        RuntimeException.class,
                        () -> officerAssignmentService.add(dto)
                ).getMessage()
        );

        verify(officerAssignmentRepository,
                never())
                .save(any());
    }

    @Test
    public void addTestInvalidIncident() {

        OfficerAssignmentReqDto dto =
                new OfficerAssignmentReqDto(
                        "Initial Assignment",
                        10,
                        1,
                        1
                );

        when(incidentRepository.fetchById(10))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Invalid Incident Id",
                Assertions.assertThrows(
                        RuntimeException.class,
                        () -> officerAssignmentService.add(dto)
                ).getMessage()
        );
    }

    @Test
    public void addTestAlreadyAssigned() {

        OfficerAssignmentReqDto dto =
                new OfficerAssignmentReqDto(
                        "Initial Assignment",
                        1,
                        1,
                        1
                );

        when(incidentRepository.fetchById(1))
                .thenReturn(Optional.of(incident));

        when(officerRepository.fetchById(1))
                .thenReturn(Optional.of(officer));

        when(officerAssignmentRepository.existsByIncidentId(1))
                .thenReturn(true);

        Assertions.assertEquals(
                "Officer is already assigned to this incident",
                Assertions.assertThrows(
                        RuntimeException.class,
                        () -> officerAssignmentService.add(dto)
                ).getMessage()
        );
    }

    @Test
    public void getByIdTestPresent() {

        when(officerAssignmentRepository.fetchById(1))
                .thenReturn(Optional.of(assignment));

        Assertions.assertNotNull(
                officerAssignmentService.getById(1)
        );

        verify(officerAssignmentRepository,
                times(1))
                .fetchById(1);
    }

    @Test
    public void reassignOfficerTest() {

        OfficerReAssignDto dto =
                new OfficerReAssignDto(
                        1,
                        1,
                        2,
                        "Reassigned"
                );

        when(officerAssignmentRepository
                .fetchByIncidentAndOfficer(1, 1))
                .thenReturn(Optional.of(assignment));

        when(officerRepository.fetchById(2))
                .thenReturn(Optional.of(newOfficer));

        officerAssignmentService.reassignOfficer(dto);

        verify(officerAssignmentRepository,
                times(1))
                .save(assignment);

        Assertions.assertEquals(
                2,
                assignment.getOfficer().getOfficerId()
        );
    }

    @Test
    public void officerWorkloadTest(){

        int page = 0;
        int size = 5;

        Pageable pageable =
                PageRequest.of(page,size);

        Object[] row1 = {1,3L};
        Object[] row2 = {2,5L};

        Page<Object[]> workloadPage =
                new PageImpl<>(List.of(row1,row2));

        when(officerAssignmentRepository
                .officerWorkload(pageable))
                .thenReturn(workloadPage);

        var result =
                officerAssignmentService
                        .officerWorkload(page,size);

        Assertions.assertEquals(
                2,
                result.size()
        );

        Assertions.assertEquals(
                "Officer Id : 1 -> 3 assignments",
                result.get(0)
        );

        Assertions.assertEquals(
                "Officer Id : 2 -> 5 assignments",
                result.get(1)
        );

        verify(officerAssignmentRepository,
                times(1))
                .officerWorkload(pageable);
    }

    @Test
    public void addTestInvalidStationHead(){

        OfficerAssignmentReqDto dto =
                new OfficerAssignmentReqDto(
                        "Initial Assignment",
                        1,
                        1,
                        99
                );

        when(incidentRepository.fetchById(1))
                .thenReturn(Optional.of(incident));

        when(officerRepository.fetchById(1))
                .thenReturn(Optional.of(officer));

        when(officerAssignmentRepository.existsByIncidentId(1))
                .thenReturn(false);

        when(stationHeadRepository.fetchById(99))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Invalid Station Head Id",
                Assertions.assertThrows(
                        RuntimeException.class,
                        () -> officerAssignmentService.add(dto)
                ).getMessage()
        );
    }

    @Test
    public void updateTest(){

        OfficerAssignmentReqDto dto =
                new OfficerAssignmentReqDto(
                        "Updated Remarks",
                        1,
                        1,
                        1
                );

        when(officerAssignmentRepository.fetchById(1))
                .thenReturn(Optional.of(assignment));

        when(incidentRepository.fetchById(1))
                .thenReturn(Optional.of(incident));

        when(officerRepository.fetchById(1))
                .thenReturn(Optional.of(officer));

        when(stationHeadRepository.fetchById(1))
                .thenReturn(Optional.of(stationHead));

        officerAssignmentService.update(1,dto);

        verify(officerAssignmentRepository,
                times(1))
                .save(assignment);

        Assertions.assertEquals(
                "Updated Remarks",
                assignment.getRemarks()
        );
    }

    @Test
    public void updateTestInvalidAssignment(){

        OfficerAssignmentReqDto dto =
                new OfficerAssignmentReqDto(
                        "Updated Remarks",
                        1,
                        1,
                        1
                );

        when(officerAssignmentRepository.fetchById(100))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Invalid Assignment Id",
                Assertions.assertThrows(
                        RuntimeException.class,
                        () -> officerAssignmentService.update(100,dto)
                ).getMessage()
        );
    }
    @Test
    public void updateTestInvalidIncident(){

        OfficerAssignmentReqDto dto =
                new OfficerAssignmentReqDto(
                        "Updated Remarks",
                        99,
                        1,
                        1
                );

        when(officerAssignmentRepository.fetchById(1))
                .thenReturn(Optional.of(assignment));

        when(incidentRepository.fetchById(99))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Invalid Incident Id",
                Assertions.assertThrows(
                        RuntimeException.class,
                        () -> officerAssignmentService.update(1,dto)
                ).getMessage()
        );
    }

    @Test
    public void updateTestInvalidOfficer(){

        OfficerAssignmentReqDto dto =
                new OfficerAssignmentReqDto(
                        "Updated Remarks",
                        1,
                        99,
                        1
                );

        when(officerAssignmentRepository.fetchById(1))
                .thenReturn(Optional.of(assignment));

        when(incidentRepository.fetchById(1))
                .thenReturn(Optional.of(incident));

        when(officerRepository.fetchById(99))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Invalid Officer Id",
                Assertions.assertThrows(
                        RuntimeException.class,
                        () -> officerAssignmentService.update(1,dto)
                ).getMessage()
        );
    }

    @Test
    public void deleteTest() {

        when(officerAssignmentRepository.fetchById(1))
                .thenReturn(Optional.of(assignment));

        officerAssignmentService.delete(1);

        verify(officerAssignmentRepository,
                times(1))
                .delete(assignment);
    }

    @Test
    public void deleteTestInvalidId() {

        when(officerAssignmentRepository.fetchById(100))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Invalid Assignment Id",
                Assertions.assertThrows(
                        RuntimeException.class,
                        () -> officerAssignmentService.delete(100)
                ).getMessage()
        );
    }

}

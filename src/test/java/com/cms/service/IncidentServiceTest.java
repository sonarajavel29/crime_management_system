package com.cms.service;

import com.cms.dto.request.IncidentReqDto;
import com.cms.dto.response.IncidentResDto;
import com.cms.exception.ResourceNotFoundException;
import com.cms.mapper.IncidentMapper;
import com.cms.model.Citizen;
import com.cms.enums.IncidentStatus;
import com.cms.model.Incident;
import com.cms.model.StationHead;
import com.cms.model.Station;
import com.cms.model.User;
import com.cms.repository.CitizenRepository;
import com.cms.repository.IncidentRepository;
import com.cms.repository.StationHeadRepository;
import com.cms.repository.StationRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class IncidentServiceTest {

    @InjectMocks
    private IncidentService incidentService;

    @Mock
    private IncidentRepository incidentRepository;

    @Mock
    private CitizenRepository citizenRepository;

    @Mock
    private StationRepository stationRepository;

    @Mock
    private StationHeadRepository stationHeadRepository;

    private Incident incident1;
    private Incident incident2;

    private Citizen citizen;

    private StationHead stationHead;
    private Station station;

    @BeforeEach
    public void init(){

        User citizenUser = new User();
        citizenUser.setUsername("citizen");

        station = new Station();
        station.setStationId(1);

        citizen = new Citizen();
        citizen.setCitizenId(1);
        citizen.setUser(citizenUser);

        User shUser = new User();
        shUser.setUsername("stationhead");

        stationHead = new StationHead();
        stationHead.setStationHeadId(1);
        stationHead.setUser(shUser);

        incident1 = new Incident();
        incident1.setIncidentId(1);
        incident1.setFIRNo("FIR001");
        incident1.setTitle("Robbery");
        incident1.setDescription("Gold Stolen");
        incident1.setIncidentType("THEFT");
        incident1.setLocation("Chennai");
        incident1.setStatus(IncidentStatus.PENDING);
        incident1.setReportedDate(LocalDateTime.now());
        incident1.setCitizen(citizen);
        incident1.setStationHead(stationHead);
        incident1.setActive(true);

        incident2 = new Incident();
        incident2.setIncidentId(2);
        incident2.setFIRNo("FIR002");
        incident2.setTitle("Accident");
        incident2.setDescription("Road Accident");
        incident2.setIncidentType("ACCIDENT");
        incident2.setLocation("Salem");
        incident2.setStatus(IncidentStatus.CLOSED);
        incident2.setReportedDate(LocalDateTime.now());
        incident2.setCitizen(citizen);
        incident2.setStationHead(stationHead);
        incident2.setActive(true);
    }

    @Test
    public void getByIdTestPresent(){

        when(incidentRepository.fetchById(1L))
                .thenReturn(Optional.of(incident1));

        IncidentResDto dto =
                IncidentMapper.mapEntityToDto(incident1);

        Assertions.assertEquals(
                dto,
                incidentService.getById(1L)
        );

        verify(incidentRepository,
                times(1))
                .fetchById(1L);
    }

    @Test
    public void getByIdTestNotPresent(){

        when(incidentRepository.fetchById(100L))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Incident Id Invalid",
                Assertions.assertThrows(
                        ResourceNotFoundException.class,
                        () -> incidentService.getById(100L)
                ).getMessage()
        );
    }

    @Test
    public void getAllTest(){

        Pageable pageable =
                PageRequest.of(0,2);

        Page<Incident> pageIncident =
                new PageImpl<>(List.of(incident1,incident2));

        when(incidentRepository.fetchAll(pageable))
                .thenReturn(pageIncident);

        Assertions.assertEquals(
                2,
                incidentService.getAll(0,2).size()
        );

        verify(incidentRepository,
                times(1))
                .fetchAll(pageable);
    }

    @Test
    public void getByStatusTest(){

        Pageable pageable =
                PageRequest.of(0,2);

        Page<Incident> pageIncident =
                new PageImpl<>(List.of(incident1));

        when(incidentRepository.getByStatus(
                "PENDING",
                pageable))
                .thenReturn(pageIncident);

        Assertions.assertEquals(
                1,
                incidentService
                        .getByStatus(
                                "PENDING",
                                0,
                                2)
                        .size()
        );

        verify(incidentRepository,
                times(1))
                .getByStatus(
                        "PENDING",
                        pageable);
    }

    @Test
    public void countIncidentByStatusTest(){

        Pageable pageable =
                PageRequest.of(0,2);

        List<Object[]> list = List.of(
                new Object[]{"PENDING",5L},
                new Object[]{"CLOSED",2L}
        );

        Page<Object[]> page =
                new PageImpl<>(list);

        when(incidentRepository
                .countIncidentsByStatus(pageable))
                .thenReturn(page);

        Assertions.assertEquals(
                2,
                incidentService
                        .countIncidentsByStatus(0,2)
                        .size()
        );
    }

    @Test
    public void countIncidentByTypeTest(){

        Pageable pageable =
                PageRequest.of(0,2);

        List<Object[]> list = List.of(
                new Object[]{"THEFT",3L},
                new Object[]{"ACCIDENT",1L}
        );

        Page<Object[]> page =
                new PageImpl<>(list);

        when(incidentRepository
                .countIncidentsByType(pageable))
                .thenReturn(page);

        Assertions.assertEquals(
                2,
                incidentService
                        .countIncidentsByType(0,2)
                        .size()
        );
    }
    @Test
    public void addTest(){

        IncidentReqDto dto =
                new IncidentReqDto(
                        "FIR003",
                        "Mobile Theft",
                        "Phone Stolen",
                        "THEFT",
                        "Chennai",
                        1L,
                        1L
                );

        when(citizenRepository.fetchById(1L))
                .thenReturn(Optional.of(citizen));

        when(stationRepository.fetchById(1L))
                .thenReturn(Optional.of(station));

        when(stationHeadRepository.findActiveByStationId(1))
                .thenReturn(Optional.of(stationHead));

        when(incidentRepository.save(any(Incident.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        incidentService.add(dto);

        ArgumentCaptor<Incident> incidentCaptor =
                ArgumentCaptor.forClass(Incident.class);

        verify(incidentRepository,
                times(2))
                .save(incidentCaptor.capture());

        Assertions.assertEquals(
                dto.title(),
                incidentCaptor.getAllValues()
                        .get(0)
                        .getTitle()
        );
    }

    @Test
    public void addTestInvalidCitizen(){

        IncidentReqDto dto =
                new IncidentReqDto(
                        "FIR003",
                        "Mobile Theft",
                        "Phone Stolen",
                        "THEFT",
                        "Chennai",
                        99L,
                        1L
                );

        when(citizenRepository.fetchById(99L))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Citizen Id Invalid",
                Assertions.assertThrows(
                        ResourceNotFoundException.class,
                        () -> incidentService.add(dto)
                ).getMessage()
        );

        verify(incidentRepository,
                never())
                .save(any(Incident.class));
    }

    @Test
    public void addTestInvalidStationHead(){

        IncidentReqDto dto =
                new IncidentReqDto(
                        "FIR003",
                        "Mobile Theft",
                        "Phone Stolen",
                        "THEFT",
                        "Chennai",
                        1L,
                        99L
                );

        when(citizenRepository.fetchById(1L))
                .thenReturn(Optional.of(citizen));

        when(stationRepository.fetchById(99L))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Station Id Invalid",
                Assertions.assertThrows(
                        ResourceNotFoundException.class,
                        () -> incidentService.add(dto)
                ).getMessage()
        );

        verify(incidentRepository,
                never())
                .save(any(Incident.class));
    }

    @Test
    public void addTestNoActiveStationHead(){

        IncidentReqDto dto =
                new IncidentReqDto(
                        "FIR003",
                        "Mobile Theft",
                        "Phone Stolen",
                        "THEFT",
                        "Chennai",
                        1L,
                        1L
                );

        when(citizenRepository.fetchById(1L))
                .thenReturn(Optional.of(citizen));

        when(stationRepository.fetchById(1L))
                .thenReturn(Optional.of(station));

        when(stationHeadRepository.findActiveByStationId(1))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "No active Station Head found for this station",
                Assertions.assertThrows(
                        ResourceNotFoundException.class,
                        () -> incidentService.add(dto)
                ).getMessage()
        );
    }

    @Test
    public void updateTest(){

        IncidentReqDto dto =
                new IncidentReqDto(
                        "FIR999",
                        "Updated Incident",
                        "Updated Description",
                        "FRAUD",
                        "Madurai",
                        1L,
                        1L
                );

        when(incidentRepository.fetchById(1L))
                .thenReturn(Optional.of(incident1));

        incidentService.update(1L,dto);

        verify(incidentRepository,
                times(1))
                .fetchById(1L);

        verify(incidentRepository,
                times(1))
                .save(incident1);

        Assertions.assertEquals(
                "FIR999",
                incident1.getFIRNo()
        );

        Assertions.assertEquals(
                "Updated Incident",
                incident1.getTitle()
        );
    }

    @Test
    public void updateTestInvalidId(){

        IncidentReqDto dto =
                new IncidentReqDto(
                        "FIR999",
                        "Updated Incident",
                        "Updated Description",
                        "FRAUD",
                        "Madurai",
                        1L,
                        1L
                );

        when(incidentRepository.fetchById(100L))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Incident Id Invalid",
                Assertions.assertThrows(
                        ResourceNotFoundException.class,
                        () -> incidentService.update(100L,dto)
                ).getMessage()
        );

        verify(incidentRepository,
                never())
                .save(any(Incident.class));
    }

    @Test
    public void deleteTest(){

        when(incidentRepository.fetchById(1L))
                .thenReturn(Optional.of(incident1));

        incidentService.delete(1L);

        verify(incidentRepository,
                times(1))
                .fetchById(1L);

        verify(incidentRepository,
                times(1))
                .save(incident1);

        Assertions.assertFalse(
                incident1.isActive()
        );
    }

    @Test
    public void deleteTestInvalidId(){

        when(incidentRepository.fetchById(100L))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Incident Id Invalid",
                Assertions.assertThrows(
                        ResourceNotFoundException.class,
                        () -> incidentService.delete(100L)
                ).getMessage()
        );

        verify(incidentRepository,
                never())
                .save(any(Incident.class));
    }


}

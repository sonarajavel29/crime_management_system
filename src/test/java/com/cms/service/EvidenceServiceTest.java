package com.cms.service;


import com.cms.dto.request.EvidenceReqDto;
import com.cms.dto.response.EvidenceResDto;
import com.cms.exception.ResourceNotFoundException;
import com.cms.mapper.EvidenceMapper;
import com.cms.model.Evidence;
import com.cms.model.Incident;
import com.cms.model.Officer;
import com.cms.model.User;
import com.cms.repository.EvidenceRepository;
import com.cms.repository.IncidentRepository;
import com.cms.repository.OfficerRepository;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
public class EvidenceServiceTest {

    @InjectMocks
    private EvidenceService evidenceService;

    @Mock
    private EvidenceRepository evidenceRepository;

    @Mock
    private IncidentRepository incidentRepository;

    @Mock
    private OfficerRepository officerRepository;

    private Evidence evidence1;
    private Evidence evidence2;

    private Incident incident;

    private Officer officer;

    @BeforeEach
    public void init(){

        User user = new User();
        user.setUsername("john");

        incident = new Incident();
        incident.setIncidentId(1);
        incident.setTitle("Robbery");

        officer = new Officer();
        officer.setOfficerId(1);
        officer.setUser(user);

        evidence1 = new Evidence();
        evidence1.setEvidenceId(1);
        evidence1.setFileName("photo.jpg");
        evidence1.setFileType("jpg");
        evidence1.setIncident(incident);
        evidence1.setOfficer(officer);
        evidence1.setUploadedDate(LocalDateTime.now());
        evidence1.setActive(true);

        evidence2 = new Evidence();
        evidence2.setEvidenceId(2);
        evidence2.setFileName("video.mp4");
        evidence2.setFileType("mp4");
        evidence2.setIncident(incident);
        evidence2.setOfficer(officer);
        evidence2.setUploadedDate(LocalDateTime.now());
        evidence2.setActive(true);
    }
    @Test
    public void getByIdTestPresent(){

        when(evidenceRepository.fetchById(1L))
                .thenReturn(Optional.of(evidence1));

        EvidenceResDto dto =
                EvidenceMapper.mapEntityToDto(evidence1);

        Assertions.assertEquals(
                dto,
                evidenceService.getById(1L)
        );

        verify(evidenceRepository,
                times(1))
                .fetchById(1L);
    }

    @Test
    public void getByIdTestNotPresent(){

        when(evidenceRepository.fetchById(100L))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Evidence Id Invalid",
                Assertions.assertThrows(
                        ResourceNotFoundException.class,
                        () -> evidenceService.getById(100L)
                ).getMessage()
        );
    }

    @Test
    public void getAllTest(){

        int page = 0;
        int size = 2;

        Pageable pageable =
                PageRequest.of(page,size);

        Page<Evidence> pageEvidence =
                new PageImpl<>(List.of(evidence1,evidence2));

        when(evidenceRepository.fetchAll(pageable))
                .thenReturn(pageEvidence);

        Assertions.assertEquals(
                2,
                evidenceService.getAll(0,2).size()
        );

        verify(evidenceRepository,
                times(1))
                .fetchAll(pageable);
    }

    @Test
    public void addTest(){

        EvidenceReqDto dto =
                new EvidenceReqDto(
                        "image.png",
                        "png",
                        1,
                        1
                );

        when(incidentRepository.fetchById(1))
                .thenReturn(Optional.of(incident));

        when(officerRepository.fetchById(1))
                .thenReturn(Optional.of(officer));

        when(evidenceRepository.save(any(Evidence.class)))
                .thenReturn(evidence1);

        evidenceService.add(dto);

        ArgumentCaptor<Evidence> evidenceCaptor =
                ArgumentCaptor.forClass(Evidence.class);

        verify(evidenceRepository,
                times(1))
                .save(evidenceCaptor.capture());

        Assertions.assertEquals(
                dto.fileName(),
                evidenceCaptor.getValue().getFileName()
        );
    }

    @Test
    public void addTestInvalidIncident(){

        EvidenceReqDto dto =
                new EvidenceReqDto(
                        "image.png",
                        "png",
                        99,
                        1
                );

        when(incidentRepository.fetchById(99))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Incident Id Invalid",
                Assertions.assertThrows(
                        ResourceNotFoundException.class,
                        () -> evidenceService.add(dto)
                ).getMessage()
        );

        verify(evidenceRepository,
                never())
                .save(any(Evidence.class));
    }

    @Test
    public void addTestInvalidOfficer(){

        EvidenceReqDto dto =
                new EvidenceReqDto(
                        "image.png",
                        "png",
                        1,
                        99
                );

        when(incidentRepository.fetchById(1))
                .thenReturn(Optional.of(incident));

        when(officerRepository.fetchById(99))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Officer Id Invalid",
                Assertions.assertThrows(
                        ResourceNotFoundException.class,
                        () -> evidenceService.add(dto)
                ).getMessage()
        );

        verify(evidenceRepository,
                never())
                .save(any(Evidence.class));
    }

    @Test
    public void getEvidenceByIncidentTest(){

        when(evidenceRepository.getEvidenceByIncident(1))
                .thenReturn(List.of(evidence1,evidence2));

        Assertions.assertEquals(
                2,
                evidenceService.getEvidenceByIncident(1).size()
        );

        verify(evidenceRepository,
                times(1))
                .getEvidenceByIncident(1);
    }

    @Test
    public void getEvidenceByOfficerTest(){

        when(evidenceRepository.getEvidenceByOfficer(1))
                .thenReturn(List.of(evidence1,evidence2));

        Assertions.assertEquals(
                2,
                evidenceService.getEvidenceByOfficer(1).size()
        );

        verify(evidenceRepository,
                times(1))
                .getEvidenceByOfficer(1);
    }

    @Test
    public void updateTest(){

        EvidenceReqDto dto =
                new EvidenceReqDto(
                        "updated.pdf",
                        "pdf",
                        1,
                        1
                );

        when(evidenceRepository.fetchById(1L))
                .thenReturn(Optional.of(evidence1));

        evidenceService.update(1L,dto);

        verify(evidenceRepository,
                times(1))
                .fetchById(1L);

        verify(evidenceRepository,
                times(1))
                .save(evidence1);

        Assertions.assertEquals(
                "updated.pdf",
                evidence1.getFileName()
        );
    }

    @Test
    public void updateTestInvalidId(){

        EvidenceReqDto dto =
                new EvidenceReqDto(
                        "updated.pdf",
                        "pdf",
                        1,
                        1
                );

        when(evidenceRepository.fetchById(100L))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Evidence Id Invalid",
                Assertions.assertThrows(
                        ResourceNotFoundException.class,
                        () -> evidenceService.update(100L,dto)
                ).getMessage()
        );

        verify(evidenceRepository,
                never())
                .save(any(Evidence.class));
    }

    @Test
    public void deleteTest(){

        when(evidenceRepository.fetchById(1L))
                .thenReturn(Optional.of(evidence1));

        evidenceService.delete(1L);

        verify(evidenceRepository,
                times(1))
                .fetchById(1L);

        verify(evidenceRepository,
                times(1))
                .save(evidence1);

        Assertions.assertFalse(
                evidence1.isActive()
        );
    }

    @Test
    public void deleteTestInvalidId(){

        when(evidenceRepository.fetchById(100L))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Evidence Id Invalid",
                Assertions.assertThrows(
                        ResourceNotFoundException.class,
                        () -> evidenceService.delete(100L)
                ).getMessage()
        );

        verify(evidenceRepository,
                never())
                .save(any(Evidence.class));
    }
}

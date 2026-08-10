package com.cms.service;


import com.cms.dto.request.SuspectReqDto;
import com.cms.dto.response.SuspectResDto;
import com.cms.exception.ResourceNotFoundException;
import com.cms.mapper.SuspectMapper;
import com.cms.model.Suspect;
import com.cms.repository.SuspectRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class SuspectServiceTest {

    @InjectMocks
    private SuspectService suspectService;

    @Mock
    private SuspectRepository suspectRepository;

    private Suspect suspect1;
    private Suspect suspect2;

    @BeforeEach
    public void init() {

        suspect1 = new Suspect();
        suspect1.setSuspectId(1L);
        suspect1.setName("Ravi");
        suspect1.setAlias("Black Ravi");
        suspect1.setIdentifyingMarks("Scar on face");
        suspect1.setPastCrimes("Theft");
        suspect1.setLastKnownLocation("Chennai");
        suspect1.setStatus("WANTED");
        suspect1.setActive(true);

        suspect2 = new Suspect();
        suspect2.setSuspectId(2L);
        suspect2.setName("Kumar");
        suspect2.setAlias("Red Kumar");
        suspect2.setIdentifyingMarks("Tattoo");
        suspect2.setPastCrimes("Robbery");
        suspect2.setLastKnownLocation("Salem");
        suspect2.setStatus("ARRESTED");
        suspect2.setActive(true);
    }

    @Test
    public void getByIdTestPresent() {

        when(suspectRepository.fetchById(1L))
                .thenReturn(Optional.of(suspect1));

        SuspectResDto dto =
                SuspectMapper.mapEntityToDto(suspect1);

        Assertions.assertEquals(
                dto,
                suspectService.getById(1L)
        );

        verify(suspectRepository,
                times(1))
                .fetchById(1L);
    }

    @Test
    public void getByIdTestNotPresent() {

        when(suspectRepository.fetchById(100L))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Suspect Id Invalid",
                Assertions.assertThrows(
                        ResourceNotFoundException.class,
                        () -> suspectService.getById(100L)
                ).getMessage()
        );
    }

    @Test
    public void getAllTest() {

        Pageable pageable =
                PageRequest.of(0, 2);

        Page<Suspect> pageSuspect =
                new PageImpl<>(List.of(suspect1, suspect2));

        when(suspectRepository.fetchAll(pageable))
                .thenReturn(pageSuspect);

        Assertions.assertEquals(
                2,
                suspectService.getAll(0, 2).size()
        );

        verify(suspectRepository,
                times(1))
                .fetchAll(pageable);
    }

    @Test
    public void addTest() {

        SuspectReqDto dto =
                new SuspectReqDto(
                        "Ravi",
                        "Black Ravi",
                        "Scar on face",
                        "Theft",
                        "Chennai",
                        "WANTED"
                );

        when(suspectRepository.save(any(Suspect.class)))
                .thenReturn(suspect1);

        suspectService.add(dto);

        ArgumentCaptor<Suspect> suspectCaptor =
                ArgumentCaptor.forClass(Suspect.class);

        verify(suspectRepository,
                times(1))
                .save(suspectCaptor.capture());

        Assertions.assertEquals(
                dto.name(),
                suspectCaptor.getValue().getName()
        );

        Assertions.assertEquals(
                dto.alias(),
                suspectCaptor.getValue().getAlias()
        );
    }

    @Test
    public void searchByNameTest() {

        when(suspectRepository.searchByName("Ravi"))
                .thenReturn(List.of(suspect1));

        Assertions.assertEquals(
                1,
                suspectService
                        .searchSuspects("Ravi", "NAME")
                        .size()
        );

        verify(suspectRepository,
                times(1))
                .searchByName("Ravi");
    }

    @Test
    public void updateTest() {

        SuspectReqDto dto =
                new SuspectReqDto(
                        "Updated Ravi",
                        "New Alias",
                        "New Mark",
                        "Fraud",
                        "Madurai",
                        "ARRESTED"
                );

        when(suspectRepository.fetchById(1L))
                .thenReturn(Optional.of(suspect1));

        suspectService.update(1L, dto);

        verify(suspectRepository,
                times(1))
                .save(suspect1);

        Assertions.assertEquals(
                "Updated Ravi",
                suspect1.getName()
        );
    }

    @Test
    public void updateTestInvalidId() {

        SuspectReqDto dto =
                new SuspectReqDto(
                        "Updated Ravi",
                        "New Alias",
                        "New Mark",
                        "Fraud",
                        "Madurai",
                        "ARRESTED"
                );

        when(suspectRepository.fetchById(100L))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Suspect Id Invalid",
                Assertions.assertThrows(
                        ResourceNotFoundException.class,
                        () -> suspectService.update(100L, dto)
                ).getMessage()
        );

        verify(suspectRepository,
                never())
                .save(any(Suspect.class));
    }

    @Test
    public void deleteTest() {

        when(suspectRepository.fetchById(1L))
                .thenReturn(Optional.of(suspect1));

        suspectService.delete(1L);

        verify(suspectRepository,
                times(1))
                .save(suspect1);

        Assertions.assertFalse(
                suspect1.isActive()
        );
    }
}
package com.cms.service;

import com.cms.dto.request.StationHeadReqDto;
import com.cms.dto.response.StationHeadResDto;
import com.cms.enums.Role;
import com.cms.exception.ResourceNotFoundException;
import com.cms.mapper.StationHeadMapper;
import com.cms.model.Station;
import com.cms.model.StationHead;
import com.cms.model.User;
import com.cms.repository.StationHeadRepository;
import com.cms.repository.StationRepository;
import com.cms.repository.UserRepository;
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

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class StationHeadServiceTest {

    @InjectMocks
    private StationHeadService stationHeadService;

    @Mock
    private StationHeadRepository stationHeadRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private StationRepository stationRepository;

    private StationHead stationHead;
    private User user;
    private Station station;

    @BeforeEach
    public void init(){

        user = new User();
        user.setId(1);
        user.setUsername("stationhead");
        user.setRole(Role.STATION_HEAD);

        station = new Station();
        station.setStationId(1);
        station.setStationTitle("Chennai Central");

        stationHead = new StationHead();
        stationHead.setStationHeadId(1);
        stationHead.setStPhone("9876543210");
        stationHead.setJoinDate(LocalDate.now());
        stationHead.setActive(true);

        stationHead.setUser(user);
        stationHead.setStation(station);
    }

    @Test
    public void getByIdTestPresent(){

        when(stationHeadRepository.fetchById(1L))
                .thenReturn(Optional.of(stationHead));

        StationHeadResDto dto =
                StationHeadMapper.mapEntityToDto(stationHead);

        Assertions.assertEquals(
                dto,
                stationHeadService.getById(1L)
        );

        verify(stationHeadRepository,
                times(1))
                .fetchById(1L);
    }

    @Test
    public void getByIdTestNotPresent(){

        when(stationHeadRepository.fetchById(100L))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Invalid Station Head Id",
                Assertions.assertThrows(
                        RuntimeException.class,
                        () -> stationHeadService.getById(100L)
                ).getMessage()
        );
    }

    @Test
    public void getAllTest(){

        int page = 0;
        int size = 2;

        Pageable pageable =
                PageRequest.of(page,size);

        Page<StationHead> pageStationHead =
                new PageImpl<>(List.of(stationHead));

        when(stationHeadRepository.fetchAll(pageable))
                .thenReturn(pageStationHead);

        Assertions.assertEquals(
                1,
                stationHeadService.getAll(page,size).size()
        );

        verify(stationHeadRepository,
                times(1))
                .fetchAll(pageable);
    }

    @Test
    public void addTest(){

        StationHeadReqDto dto =
                new StationHeadReqDto(
                        "9999999999",
                        1,
                        1
                );

        when(userRepository.fetchById(1L))
                .thenReturn(Optional.of(user));

        when(stationRepository.fetchById(1L))
                .thenReturn(Optional.of(station));

        when(stationHeadRepository.save(any(StationHead.class)))
                .thenReturn(stationHead);

        stationHeadService.add(dto);

        ArgumentCaptor<StationHead> captor =
                ArgumentCaptor.forClass(StationHead.class);

        verify(stationHeadRepository,
                times(1))
                .save(captor.capture());

        Assertions.assertEquals(
                dto.stPhone(),
                captor.getValue().getStPhone()
        );
    }

    @Test
    public void addTestInvalidUser(){

        StationHeadReqDto dto =
                new StationHeadReqDto(
                        "9999999999",
                        99,
                        1
                );

        when(userRepository.fetchById(99L))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Invalid User Id",
                Assertions.assertThrows(
                        RuntimeException.class,
                        () -> stationHeadService.add(dto)
                ).getMessage()
        );

        verify(stationHeadRepository,
                never())
                .save(any(StationHead.class));
    }

    @Test
    public void addTestInvalidStation(){

        StationHeadReqDto dto =
                new StationHeadReqDto(
                        "9999999999",
                        1,
                        99
                );

        when(userRepository.fetchById(1L))
                .thenReturn(Optional.of(user));

        when(stationRepository.fetchById(99L))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Invalid Station Id",
                Assertions.assertThrows(
                        RuntimeException.class,
                        () -> stationHeadService.add(dto)
                ).getMessage()
        );

        verify(stationHeadRepository,
                never())
                .save(any(StationHead.class));
    }

    @Test
    public void getByUsernameTestPresent(){

        when(stationHeadRepository
                .findByUserUsername("stationhead"))
                .thenReturn(Optional.of(stationHead));

        Assertions.assertEquals(
                "stationhead",
                stationHeadService
                        .getByUsername("stationhead")
                        .username()
        );
    }

    @Test
    public void getByUsernameTestNotPresent(){

        when(stationHeadRepository
                .findByUserUsername("unknown"))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Station Head profile not found",
                Assertions.assertThrows(
                        ResourceNotFoundException.class,
                        () -> stationHeadService
                                .getByUsername("unknown")
                ).getMessage()
        );
    }

    @Test
    public void updateTest(){

        StationHeadReqDto dto =
                new StationHeadReqDto(
                        "8888888888",
                        1,
                        1
                );

        when(stationHeadRepository.fetchById(1L))
                .thenReturn(Optional.of(stationHead));

        when(userRepository.fetchById(1L))
                .thenReturn(Optional.of(user));

        when(stationRepository.fetchById(1L))
                .thenReturn(Optional.of(station));

        stationHeadService.update(1L,dto);

        verify(stationHeadRepository,
                times(1))
                .save(stationHead);

        Assertions.assertEquals(
                "8888888888",
                stationHead.getStPhone()
        );
    }

    @Test
    public void updateTestInvalidId(){

        StationHeadReqDto dto =
                new StationHeadReqDto(
                        "8888888888",
                        1,
                        1
                );

        when(stationHeadRepository.fetchById(100L))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Invalid Station Head Id",
                Assertions.assertThrows(
                        RuntimeException.class,
                        () -> stationHeadService.update(100L,dto)
                ).getMessage()
        );
    }

    @Test
    public void updateTestInvalidUser(){

        StationHeadReqDto dto =
                new StationHeadReqDto(
                        "8888888888",
                        99,
                        1
                );

        when(stationHeadRepository.fetchById(1L))
                .thenReturn(Optional.of(stationHead));

        when(userRepository.fetchById(99L))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Invalid User Id",
                Assertions.assertThrows(
                        RuntimeException.class,
                        () -> stationHeadService.update(1L,dto)
                ).getMessage()
        );
    }

    @Test
    public void updateTestInvalidStation(){

        StationHeadReqDto dto =
                new StationHeadReqDto(
                        "8888888888",
                        1,
                        99
                );

        when(stationHeadRepository.fetchById(1L))
                .thenReturn(Optional.of(stationHead));

        when(userRepository.fetchById(1L))
                .thenReturn(Optional.of(user));

        when(stationRepository.fetchById(99L))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Invalid Station Id",
                Assertions.assertThrows(
                        RuntimeException.class,
                        () -> stationHeadService.update(1L,dto)
                ).getMessage()
        );
    }

    @Test
    public void deleteTest(){

        when(stationHeadRepository.fetchById(1L))
                .thenReturn(Optional.of(stationHead));

        stationHeadService.delete(1L);

        verify(stationHeadRepository,
                times(1))
                .save(stationHead);

        Assertions.assertFalse(
                stationHead.isActive()
        );
    }

    @Test
    public void deleteTestInvalidId(){

        when(stationHeadRepository.fetchById(100L))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Invalid Station Head Id",
                Assertions.assertThrows(
                        RuntimeException.class,
                        () -> stationHeadService.delete(100L)
                ).getMessage()
        );

        verify(stationHeadRepository,
                never())
                .save(any(StationHead.class));
    }
}

package com.cms.service;

import com.cms.dto.request.OfficerReqDto;
import com.cms.dto.response.OfficerResDto;
import com.cms.enums.Role;
import com.cms.model.Officer;
import com.cms.model.Station;
import com.cms.model.User;
import com.cms.repository.OfficerRepository;
import com.cms.repository.StationRepository;
import com.cms.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class OfficerServiceTest {

    @Mock
    private OfficerRepository officerRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private StationRepository stationRepository;

    @InjectMocks
    private OfficerService officerService;

    private Officer createOfficer() {

        User user = new User();
        user.setUsername("john");
        user.setRole(Role.OFFICER);

        Station station = new Station();
        station.setStationTitle("Central Station");
        station.setStationAddress("Chennai");

        Officer officer = new Officer();
        officer.setOfficerId(1);
        officer.setBadgeNo("B101");
        officer.setDepartment("Crime");
        officer.setOfficerRank("Inspector");
        officer.setJoinDate(LocalDate.now());
        officer.setActive(true);

        officer.setUser(user);
        officer.setStation(station);

        return officer;
    }

    @Test
    void addTest() {

        User user = new User();

        Station station = new Station();

        Officer officer = createOfficer();

        OfficerReqDto dto =
                new OfficerReqDto(
                        "B101",
                        "Crime",
                        "Inspector",
                        1L,
                        1L
                );

        when(userRepository.fetchById(1L))
                .thenReturn(Optional.of(user));

        when(stationRepository.fetchById(1L))
                .thenReturn(Optional.of(station));

        when(officerRepository.save(any(Officer.class)))
                .thenReturn(officer);

        OfficerResDto result = officerService.add(dto);

        assertNotNull(result);

        verify(userRepository).fetchById(1L);
        verify(stationRepository).fetchById(1L);
        verify(officerRepository).save(any(Officer.class));
    }

    @Test
    void addTestInvalidUser() {

        OfficerReqDto dto =
                new OfficerReqDto(
                        "B101",
                        "Crime",
                        "Inspector",
                        99L,
                        1L
                );

        when(userRepository.fetchById(99L))
                .thenReturn(Optional.empty());

        RuntimeException ex =
                assertThrows(
                        RuntimeException.class,
                        () -> officerService.add(dto)
                );

        assertEquals("Invalid User Id", ex.getMessage());
    }

    @Test
    void addTestInvalidStation() {

        User user = new User();

        OfficerReqDto dto =
                new OfficerReqDto(
                        "B101",
                        "Crime",
                        "Inspector",
                        1L,
                        99L
                );

        when(userRepository.fetchById(1L))
                .thenReturn(Optional.of(user));

        when(stationRepository.fetchById(99L))
                .thenReturn(Optional.empty());

        RuntimeException ex =
                assertThrows(
                        RuntimeException.class,
                        () -> officerService.add(dto)
                );

        assertEquals("Invalid Station Id", ex.getMessage());
    }

    @Test
    void getAllTest() {

        Officer officer1 = createOfficer();
        Officer officer2 = createOfficer();

        Page<Officer> page =
                new PageImpl<>(List.of(officer1, officer2));

        when(officerRepository.fetchAll(any(Pageable.class)))
                .thenReturn(page);

        List<OfficerResDto> result =
                officerService.getAll(0, 10);

        assertEquals(2, result.size());

        verify(officerRepository)
                .fetchAll(any(Pageable.class));
    }

    @Test
    void getByIdTest() {

        Officer officer = createOfficer();

        when(officerRepository.fetchById(1L))
                .thenReturn(Optional.of(officer));

        OfficerResDto result =
                officerService.getById(1L);

        assertNotNull(result);

        verify(officerRepository)
                .fetchById(1L);
    }

    @Test
    void getByIdInvalidIdTest() {

        when(officerRepository.fetchById(100L))
                .thenReturn(Optional.empty());

        RuntimeException ex =
                assertThrows(
                        RuntimeException.class,
                        () -> officerService.getById(100L)
                );

        assertEquals("Officer Id Invalid", ex.getMessage());
    }

    @Test
    void updateTest() {

        Officer officer = createOfficer();

        User user = new User();

        Station station = new Station();

        OfficerReqDto dto =
                new OfficerReqDto(
                        "B999",
                        "Cyber",
                        "DSP",
                        1L,
                        1L
                );

        when(officerRepository.fetchById(1))
                .thenReturn(Optional.of(officer));

        when(userRepository.fetchById(1L))
                .thenReturn(Optional.of(user));

        when(stationRepository.fetchById(1L))
                .thenReturn(Optional.of(station));

        officerService.update(1L, dto);

        verify(officerRepository).fetchById(1);
        verify(userRepository).fetchById(1L);
        verify(stationRepository).fetchById(1L);
        verify(officerRepository).save(officer);
    }

    @Test
    void updateTestInvalidOfficerId() {

        OfficerReqDto dto =
                new OfficerReqDto(
                        "B999",
                        "Cyber",
                        "DSP",
                        1L,
                        1L
                );

        when(officerRepository.fetchById(99))
                .thenReturn(Optional.empty());

        RuntimeException ex =
                assertThrows(
                        RuntimeException.class,
                        () -> officerService.update(99L, dto)
                );

        assertEquals("Invalid Officer Id", ex.getMessage());
    }

    @Test
    void deleteTest() {

        Officer officer = createOfficer();

        when(officerRepository.fetchById(1))
                .thenReturn(Optional.of(officer));

        officerService.delete(1L);

        assertFalse(officer.isActive());

        verify(officerRepository).save(officer);
    }

    @Test
    void deleteTestInvalidId() {

        when(officerRepository.fetchById(99))
                .thenReturn(Optional.empty());

        RuntimeException ex =
                assertThrows(
                        RuntimeException.class,
                        () -> officerService.delete(99L)
                );

        assertEquals("Invalid Officer Id", ex.getMessage());
    }
}

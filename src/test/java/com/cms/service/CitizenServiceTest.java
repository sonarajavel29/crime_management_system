package com.cms.service;


import com.cms.dto.request.CitizenReqDto;
import com.cms.dto.response.CitizenResDto;
import com.cms.enums.Role;
import com.cms.exception.ResourceNotFoundException;
import com.cms.mapper.CitizenMapper;
import com.cms.model.Citizen;
import com.cms.model.User;
import com.cms.repository.CitizenRepository;
import com.cms.repository.UserRepository;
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

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CitizenServiceTest {

    @InjectMocks
    private CitizenService citizenService;

    @Mock
    private CitizenRepository citizenRepository;

    @Mock
    private UserRepository userRepository;

    private Citizen citizen1;
    private Citizen citizen2;

    private User user1;


    @BeforeEach
    public void init(){

        user1 = new User();
        user1.setUsername("john");
        user1.setRole(Role.CITIZEN);


        User user2 = new User();
        user2.setUsername("jane");
        user2.setRole(Role.CITIZEN);

        citizen1 = new Citizen();
        citizen1.setAadharNum("111122223333");
        citizen1.setDob(LocalDate.of(1998, 5, 10));
        citizen1.setActive(true);
        citizen1.setUser(user1);

        citizen2 = new Citizen();
        citizen2.setAadharNum("444455556666");
        citizen2.setDob(LocalDate.of(2000, 8, 15));

        citizen2.setActive(true);
        citizen2.setUser(user2);
    }

    @Test
    public void getByIdTestPresent(){

        when(citizenRepository.fetchById(1L))
                .thenReturn(Optional.of(citizen1));

        CitizenResDto dto =
                CitizenMapper.mapEntityToDto(citizen1);

        Assertions.assertEquals(
                dto,
                citizenService.getById(1L)
        );

        verify(citizenRepository,
                times(1))
                .fetchById(1L);
    }

    @Test
    public void getByIdTestNotPresent(){

        when(citizenRepository.fetchById(10L))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Citizen Id Invalid",
                Assertions.assertThrows(
                        ResourceNotFoundException.class,
                        () -> citizenService.getById(10L)
                ).getMessage()
        );
    }

    @Test
    public void getAllTest(){

        int page = 0;
        int size = 2;

        if(size <= 0){
            throw new ResourceNotFoundException("Size must be greater than zero");
        }

        Pageable pageable =
                PageRequest.of(page,size);

        Page<Citizen> pageCitizen =
                new PageImpl<>(List.of(citizen1,citizen2));

        when(citizenRepository.fetchAll(pageable))
                .thenReturn(pageCitizen);

        Assertions.assertEquals(
                2,
                citizenService.getAll(0,2).size()
        );

        verify(citizenRepository,
                times(1))
                .fetchAll(pageable);
    }

    @Test
    public void addTest(){

        CitizenReqDto dto =
                new CitizenReqDto(
                        "999988887777",
                         LocalDate.of(1999, 1, 1),
                        1L
                );

        when(userRepository.fetchById(1L))
                .thenReturn(Optional.of(user1));

        when(citizenRepository.save(any(Citizen.class)))
                .thenReturn(citizen1);

        citizenService.add(dto);

        ArgumentCaptor<Citizen> citizenCaptor =
                ArgumentCaptor.forClass(Citizen.class);

        verify(citizenRepository,
                times(1))
                .save(citizenCaptor.capture());

        Assertions.assertEquals(
                dto.aadharNum(),
                citizenCaptor.getValue().getAadharNum()
        );
    }

    @Test
    public void addTestInvalidUser(){

        CitizenReqDto dto =
                new CitizenReqDto(
                        "999988887777",
                        LocalDate.of(1999, 1, 1),
                        99
                );

        when(userRepository.fetchById(99L))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Invalid User Id",
                Assertions.assertThrows(
                        ResourceNotFoundException.class,
                        () -> citizenService.add(dto)
                ).getMessage()
        );

        verify(citizenRepository,
                never())
                .save(any(Citizen.class));
    }

    @Test
    public void updateTest(){

        CitizenReqDto dto =
                new CitizenReqDto(
                        "777766665555",
                        LocalDate.of(1999, 1, 1),
                        1L
                );

        when(citizenRepository.fetchById(1L))
                .thenReturn(Optional.of(citizen1));

        citizenService.update(1L,dto);

        verify(citizenRepository,
                times(1))
                .fetchById(1L);

        verify(citizenRepository,
                times(1))
                .save(citizen1);

        Assertions.assertEquals(
                "777766665555",
                citizen1.getAadharNum()
        );
    }

    @Test
    public void updateTestInvalidId(){

        CitizenReqDto dto =
                new CitizenReqDto(
                        "777766665555",
                        LocalDate.of(1999, 1, 1),
                        1L
                );

        when(citizenRepository.fetchById(100L))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Citizen Id Invalid",
                Assertions.assertThrows(
                        ResourceNotFoundException.class,
                        () -> citizenService.update(100L,dto)
                ).getMessage()
        );

        verify(citizenRepository,
                never())
                .save(any(Citizen.class));
    }

    @Test
    public void deleteTest(){

        when(citizenRepository.fetchById(1L))
                .thenReturn(Optional.of(citizen1));

        citizenService.delete(1L);

        verify(citizenRepository,
                times(1))
                .fetchById(1L);

        verify(citizenRepository,
                times(1))
                .save(citizen1);

        Assertions.assertFalse(
                citizen1.isActive()
        );
    }

    @Test
    public void deleteTestInvalidId(){

        when(citizenRepository.fetchById(100L))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Citizen Id Invalid",
                Assertions.assertThrows(
                        ResourceNotFoundException.class,
                        () -> citizenService.delete(100L)
                ).getMessage()
        );

        verify(citizenRepository,
                never())
                .save(any(Citizen.class));
    }


}

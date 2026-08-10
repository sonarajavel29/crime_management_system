package com.cms.service;

import com.cms.dto.request.StationReqDto;
import com.cms.dto.response.StationResDto;
import com.cms.mapper.StationMapper;
import com.cms.model.Station;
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

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class StationServiceTest {

    @InjectMocks
    private StationService stationService;

    @Mock
    private StationRepository stationRepository;

    private Station station1;
    private Station station2;

    @BeforeEach
    public void init(){

        station1 = new Station();
        station1.setStationId(1);
        station1.setStationTitle("Central Station");
        station1.setStationAddress("Chennai");

        station2 = new Station();
        station2.setStationId(2);
        station2.setStationTitle("North Station");
        station2.setStationAddress("Salem");
    }

    @Test
    public void getByIdTestPresent(){

        when(stationRepository.fetchById(1L))
                .thenReturn(Optional.of(station1));

        StationResDto dto =
                StationMapper.mapEntityToDto(station1);

        Assertions.assertEquals(
                dto,
                stationService.getById(1L)
        );

        verify(stationRepository,
                times(1))
                .fetchById(1L);
    }

    @Test
    public void getByIdTestNotPresent(){

        when(stationRepository.fetchById(100L))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Invalid Station Id",
                Assertions.assertThrows(
                        RuntimeException.class,
                        () -> stationService.getById(100L)
                ).getMessage()
        );
    }

    @Test
    public void getAllTest(){

        Pageable pageable =
                PageRequest.of(0,2);

        Page<Station> pageStation =
                new PageImpl<>(List.of(station1,station2));

        when(stationRepository.fetchAll(pageable))
                .thenReturn(pageStation);

        Assertions.assertEquals(
                2,
                stationService.getAll(0,2).size()
        );

        verify(stationRepository,
                times(1))
                .fetchAll(pageable);
    }

    @Test
    public void addTest(){

        StationReqDto dto =
                new StationReqDto(
                        "New Station",
                        "Madurai"
                );

        when(stationRepository.save(any(Station.class)))
                .thenReturn(new Station());

        stationService.add(dto);

        ArgumentCaptor<Station> stationCaptor =
                ArgumentCaptor.forClass(Station.class);

        verify(stationRepository,
                times(1))
                .save(stationCaptor.capture());

        Assertions.assertEquals(
                dto.stationTitle(),
                stationCaptor.getValue().getStationTitle()
        );

        Assertions.assertEquals(
                dto.stationAddress(),
                stationCaptor.getValue().getStationAddress()
        );
    }


    @Test
    public void updateTest(){

        StationReqDto dto =
                new StationReqDto(
                        "Updated Station",
                        "Coimbatore"
                );

        when(stationRepository.findById(1L))
                .thenReturn(Optional.of(station1));

        stationService.update(1L,dto);

        verify(stationRepository,
                times(1))
                .findById(1L);

        verify(stationRepository,
                times(1))
                .save(station1);

        Assertions.assertEquals(
                "Updated Station",
                station1.getStationTitle()
        );

        Assertions.assertEquals(
                "Coimbatore",
                station1.getStationAddress()
        );
    }

    @Test
    public void updateTestInvalidId(){

        StationReqDto dto =
                new StationReqDto(
                        "Updated Station",
                        "Coimbatore"
                );

        when(stationRepository.findById(100L))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Station Id Invalid",
                Assertions.assertThrows(
                        RuntimeException.class,
                        () -> stationService.update(100L,dto)
                ).getMessage()
        );

        verify(stationRepository,
                never())
                .save(any(Station.class));
    }

    @Test
    public void deleteTest(){

        when(stationRepository.findById(1L))
                .thenReturn(Optional.of(station1));

        stationService.delete(1L);

        verify(stationRepository,
                times(1))
                .findById(1L);

        verify(stationRepository,
                times(1))
                .delete(station1);
    }

    @Test
    public void deleteTestInvalidId(){

        when(stationRepository.findById(100L))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Station Id Invalid",
                Assertions.assertThrows(
                        RuntimeException.class,
                        () -> stationService.delete(100L)
                ).getMessage()
        );

        verify(stationRepository,
                never())
                .delete(any(Station.class));
    }
}
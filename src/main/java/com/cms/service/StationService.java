package com.cms.service;

import com.cms.dto.request.StationReqDto;
import com.cms.dto.response.StationResDto;
import com.cms.mapper.StationMapper;
import com.cms.model.Station;
import com.cms.repository.StationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StationService {

    private final StationRepository stationRepository;

    public Station add(StationReqDto stationReqDto) {

        Station station = StationMapper.mapDtoToEntity(stationReqDto);

        return stationRepository.save(station);
    }

    public List<StationResDto> getAll(int page, int size) {

        Pageable pageable =  PageRequest.of(page,size);

        List<Station> list = stationRepository.fetchAll(pageable).getContent();
        return list.stream()
                .map(StationMapper::mapEntityToDto)
                .toList();
    }

    public StationResDto getById(long id) {

        Station station = stationRepository.fetchById(id)
                .orElseThrow(() -> new RuntimeException("Invalid Station Id"));

        return StationMapper.mapEntityToDto(station);
    }

    public void update(long id, StationReqDto stationReqDto) {

        Station stationDB = stationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Station Id Invalid"));

        stationDB.setStationTitle(stationReqDto.stationTitle());
        stationDB.setStationAddress(stationReqDto.stationAddress());

        stationRepository.save(stationDB);
    }

    public void delete(long id) {

        Station station = stationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Station Id Invalid"));

        stationRepository.delete(station);
    }
}
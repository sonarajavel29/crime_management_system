package com.cms.mapper;

import com.cms.dto.request.StationReqDto;
import com.cms.dto.response.StationResDto;
import com.cms.model.Station;
import org.springframework.stereotype.Component;

@Component
public class StationMapper {

    public static Station mapDtoToEntity(StationReqDto dto){

        Station station = new Station();

        station.setStationTitle(dto.stationTitle());
        station.setStationAddress(dto.stationAddress());

        return station;
    }

    public static StationResDto mapEntityToDto(Station station){

        return new StationResDto(
                station.getStationId(),
                station.getStationTitle(),
                station.getStationAddress()
        );
    }
}
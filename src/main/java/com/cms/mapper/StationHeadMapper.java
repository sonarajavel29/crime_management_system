package com.cms.mapper;
import com.cms.dto.request.StationHeadReqDto;
import com.cms.dto.response.StationHeadResDto;
import com.cms.model.StationHead;

import java.time.LocalDate;
public class StationHeadMapper {

    public static StationHead mapDtoToEntity(StationHeadReqDto dto){

        StationHead stationHead = new StationHead();

        stationHead.setStPhone(dto.stPhone());
        stationHead.setJoinDate(LocalDate.now());
        stationHead.setActive(true);

        return stationHead;
    }

    public static StationHeadResDto mapEntityToDto(StationHead stationHead){

        return new StationHeadResDto(
                stationHead.getStationHeadId(),
                stationHead.getStPhone(),
                stationHead.getJoinDate(),
                stationHead.getUser().getUsername(),
                stationHead.getUser().getRole().name(),
                stationHead.getStation().getStationTitle()
        );
    }
}

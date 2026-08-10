package com.cms.mapper;

import com.cms.dto.request.OfficerReqDto;
import com.cms.dto.response.OfficerResDto;
import com.cms.model.Officer;
import org.springframework.stereotype.Component;

import java.time.LocalDate;


@Component
public class OfficerMapper {

    public static Officer mapDtoToEntity(OfficerReqDto dto){

        Officer officer = new Officer();

        officer.setBadgeNo(dto.badgeNo());
        officer.setDepartment(dto.department());
        officer.setOfficerRank(dto.officerRank());
        officer.setJoinDate(LocalDate.now());
        officer.setActive(true);

        return officer;
    }

    public static OfficerResDto mapEntityToDto(Officer officer){

        return new OfficerResDto(
                officer.getOfficerId(),
                officer.getBadgeNo(),
                officer.getDepartment(),
                officer.getOfficerRank(),
                officer.getJoinDate(),
                officer.getUser().getUsername(),
                officer.getUser().getRole().name(),
                officer.getStation().getStationTitle(),
                officer.getStation().getStationAddress()


        );

    }


}

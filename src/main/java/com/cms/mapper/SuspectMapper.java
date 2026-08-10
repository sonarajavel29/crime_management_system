package com.cms.mapper;

import com.cms.dto.request.SuspectReqDto;
import com.cms.dto.response.SuspectResDto;
import com.cms.model.Suspect;
import org.springframework.stereotype.Component;


@Component
public class SuspectMapper {

    public static Suspect mapDtoToEntity(SuspectReqDto dto) {
        Suspect suspect = new Suspect();
        suspect.setName(dto.name());
        suspect.setAlias(dto.alias());
        suspect.setIdentifyingMarks(dto.identifyingMarks());
        suspect.setPastCrimes(dto.pastCrimes());
        suspect.setLastKnownLocation(dto.lastKnownLocation());
        suspect.setStatus(dto.status());
        return suspect;
    }

    public static SuspectResDto mapEntityToDto(Suspect suspect) {
        return new SuspectResDto(
                suspect.getSuspectId(),
                suspect.getName(),
                suspect.getAlias(),
                suspect.getIdentifyingMarks(),
                suspect.getPastCrimes(),
                suspect.getLastKnownLocation(),
                suspect.getStatus()
        );
    }
}
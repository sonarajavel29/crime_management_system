package com.cms.mapper;
import com.cms.dto.request.CitizenReqDto;
import com.cms.dto.response.CitizenResDto;
import com.cms.model.Citizen;
import org.springframework.stereotype.Component;


@Component
public class CitizenMapper {

    public static Citizen mapDtoToEntity(CitizenReqDto dto){

        Citizen citizen = new Citizen();

        citizen.setAadharNum(dto.aadharNum());
        citizen.setDob(dto.dob());

        return citizen;
    }

    public static CitizenResDto mapEntityToDto(Citizen citizen){

        return new CitizenResDto(
                citizen.getCitizenId(),
                citizen.getUser().getUsername(),
                citizen.getUser().getRole().name()
        );
    }
}

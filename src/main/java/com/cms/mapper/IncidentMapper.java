package com.cms.mapper;
import com.cms.dto.request.IncidentReqDto;
import com.cms.dto.response.IncidentResDto;
import com.cms.model.Incident;
import org.springframework.stereotype.Component;

@Component
public class IncidentMapper {

    public static Incident mapDtoToEntity(IncidentReqDto dto){

        Incident incident = new Incident();

        incident.setFIRNo(dto.FIRNo());
        incident.setTitle(dto.title());
        incident.setDescription(dto.description());
        incident.setIncidentType(dto.incidentType());
        incident.setLocation(dto.location());

        return incident;
    }

    public static IncidentResDto mapEntityToDto(Incident incident){

        return new IncidentResDto(
                incident.getIncidentId(),
                incident.getFIRNo(),
                incident.getTitle(),
                incident.getIncidentType(),
                incident.getLocation(),
                incident.getStatus(),
                incident.getReportedDate(),
                incident.getCitizen().getUser().getUsername(),
                incident.getStationHead().getUser().getUsername()
        );
    }
}

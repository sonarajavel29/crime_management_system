package com.cms.mapper;

import com.cms.dto.request.OfficerAssignmentReqDto;
import com.cms.dto.response.OfficerAssignmentResDto;
import com.cms.model.OfficerAssignment;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;


@Component
public class OfficerAssignmentMapper {
    public static OfficerAssignment mapDtoToEntity(
            OfficerAssignmentReqDto dto){

        OfficerAssignment assignment = new OfficerAssignment();

        assignment.setRemarks(dto.remarks());
        assignment.setAssignedDate(LocalDateTime.now());

        return assignment;
    }

    public static OfficerAssignmentResDto mapEntityToDto(
            OfficerAssignment assignment){

        return new OfficerAssignmentResDto(

                assignment.getAssignmentId(),
                assignment.getAssignedDate(),
                assignment.getRemarks(),
                assignment.getAssignmentStatus(),

                assignment.getIncident().getIncidentId(),
                assignment.getIncident().getTitle(),

                assignment.getOfficer().getOfficerId(),
                assignment.getOfficer().getBadgeNo(),

                assignment.getStationHead().getStationHeadId(),
                assignment.getStationHead().getStPhone()
        );
    }
}

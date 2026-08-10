package com.cms.mapper;

import com.cms.dto.request.IncidentHistoryReqDto;
import com.cms.dto.response.IncidentHistoryResDto;
import com.cms.model.IncidentHistory;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class IncidentHistoryMapper {

    public static IncidentHistory mapDtoToEntity(
            IncidentHistoryReqDto dto){

        IncidentHistory history = new IncidentHistory();

        history.setOldStatus(dto.oldStatus());
        history.setNewStatus(dto.newStatus());
        history.setRemarks(dto.remarks());
        history.setUpdatedDate(LocalDateTime.now());

        return history;
    }

    public static IncidentHistoryResDto mapEntityToDto(
            IncidentHistory history){

        return new IncidentHistoryResDto(

                history.getHistoryId(),
                history.getOldStatus(),
                history.getNewStatus(),
                history.getUpdatedDate(),
                history.getRemarks(),

                history.getIncident().getIncidentId(),
                history.getIncident().getTitle()
        );
    }
}
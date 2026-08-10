package com.cms.mapper;
import com.cms.dto.request.EvidenceReqDto;
import com.cms.dto.response.EvidenceResDto;
import com.cms.model.Evidence;
import org.springframework.stereotype.Component;


@Component
public class EvidenceMapper {

    public static Evidence mapDtoToEntity(EvidenceReqDto dto){

        Evidence evidence = new Evidence();

        evidence.setFileName(dto.fileName());
        evidence.setFileType(dto.fileType());
        evidence.setActive(true);
        evidence.setApprovalStatus("PENDING");
        return evidence;
    }

    public static EvidenceResDto mapEntityToDto(Evidence evidence){

        return new EvidenceResDto(
                evidence.getEvidenceId(),
                evidence.getFileName(),
                evidence.getFileType(),
                evidence.getUploadedDate(),
                evidence.getIncident().getTitle(),
                evidence.getOfficer().getUser().getUsername(),
                evidence.getApprovalStatus(),
                evidence.getReviewRemarks(),
                evidence.getFilePath()
        );
    }
}

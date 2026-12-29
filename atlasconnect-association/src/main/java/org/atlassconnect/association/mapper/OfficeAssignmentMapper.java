package org.atlassconnect.association.mapper;

import org.atlassconnect.association.dto.request.OfficeAssignmentCreateRequest;
import org.atlassconnect.association.dto.response.OfficeAssignmentResponse;
import org.atlassconnect.association.entity.OfficeAssignment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OfficeAssignmentMapper {

    @Mapping(target = "association", ignore = true)
    @Mapping(target = "villager", ignore = true)
    OfficeAssignment toEntity(OfficeAssignmentCreateRequest request);

    @Mapping(target = "associationId", source = "association.id")
    @Mapping(target = "villagerId", source = "villager.id")
    OfficeAssignmentResponse toResponse(OfficeAssignment officeAssignment);
}

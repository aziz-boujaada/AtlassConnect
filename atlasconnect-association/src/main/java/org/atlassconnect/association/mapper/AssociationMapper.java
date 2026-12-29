package org.atlassconnect.association.mapper;

import org.atlassconnect.association.dto.request.AssociationCreateRequest;
import org.atlassconnect.association.dto.response.AssociationResponse;
import org.atlassconnect.association.entity.Association;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AssociationMapper {

    Association toEntity(AssociationCreateRequest request);

    AssociationResponse toResponse(Association association);
}
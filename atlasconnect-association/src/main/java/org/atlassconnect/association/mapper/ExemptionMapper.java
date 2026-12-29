package org.atlassconnect.association.mapper;

import org.atlassconnect.association.dto.request.ExemptionCreateRequest;
import org.atlassconnect.association.dto.response.ExemptionResponse;
import org.atlassconnect.association.entity.Exemption;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ExemptionMapper {

    @Mapping(target = "membership", ignore = true)
    Exemption toEntity(ExemptionCreateRequest request);

    @Mapping(target = "membershipId", source = "membership.id")
    ExemptionResponse toResponse(Exemption exemption);
}

package org.atlassconnect.association.mapper;

import org.atlassconnect.association.dto.request.VillageCreateRequest;
import org.atlassconnect.association.dto.response.VillageResponse;
import org.atlassconnect.association.entity.Village;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface VillageMapper {

    @Mapping(target = "association", ignore = true)
    Village toEntity(VillageCreateRequest request);

    @Mapping(target = "associationId", source = "association.id")
    VillageResponse toResponse(Village village);
}

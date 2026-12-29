package org.atlassconnect.association.mapper;

import org.atlassconnect.association.dto.request.VillagerCreateRequest;
import org.atlassconnect.association.dto.response.VillagerResponse;
import org.atlassconnect.association.entity.Villager;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface VillagerMapper {

    @Mapping(target = "village", ignore = true)
    Villager toEntity(VillagerCreateRequest request);

    @Mapping(target = "villageId", source = "village.id")
    VillagerResponse toResponse(Villager villager);
}

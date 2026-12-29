package org.atlassconnect.association.mapper;

import org.atlassconnect.association.dto.request.MembershipCreateRequest;
import org.atlassconnect.association.dto.response.MembershipResponse;
import org.atlassconnect.association.entity.Membership;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface MembershipMapper {

    @Mapping(target = "villager", ignore = true)
    @Mapping(target = "association", ignore = true)
    Membership toEntity(MembershipCreateRequest request);

    @Mapping(target = "villagerId", source = "villager.id")
    @Mapping(target = "associationId", source = "association.id")
    MembershipResponse toResponse(Membership membership);
}

package org.atlassconnect.association.mapper;

import org.atlassconnect.association.dto.request.SubscriptionPaymentCreateRequest;
import org.atlassconnect.association.dto.response.SubscriptionPaymentResponse;
import org.atlassconnect.association.entity.SubscriptionPayment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface SubscriptionPaymentMapper {

    @Mapping(target = "membership", ignore = true)
    SubscriptionPayment toEntity(SubscriptionPaymentCreateRequest request);

    @Mapping(target = "membershipId", source = "membership.id")
    SubscriptionPaymentResponse toResponse(SubscriptionPayment payment);
}

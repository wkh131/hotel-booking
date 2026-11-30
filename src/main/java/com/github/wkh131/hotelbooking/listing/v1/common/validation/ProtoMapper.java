package com.github.wkh131.hotelbooking.listing.v1.common.validation;

public interface ProtoMapper<M, R> {
    R toProto(M rModel);

    M fromProto(R proto);
}

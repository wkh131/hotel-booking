package com.github.wkh131.hotelbooking.listing.v1.common.validation;

import io.grpc.StatusException;

/**
 * Maps to and from domain model and resource protobuf messages.
 * @param <M> the domain model type corresponding to the protobuf message type.
 * @param <R> the protobuf message type corresponding to the domain model type.
 */
public interface ProtoMapper<M, R> {

    /**
     * Validates and translates the protobuf message to the domain model object.
     * @param proto the message to validate and translate.
     * @return the domain model object.
     */
    M fromProto(R proto, ImmutableLinkedListNode<String> fieldPath) throws StatusException;

    /**
     * Translates the domain model object to the protobuf message.
     * @param rModel the resource domain model object.
     * @return the protobuf message.
     */
    R toProto(M rModel);
}

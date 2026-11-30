package com.github.wkh131.hotelbooking.listing.v1.common.validation.proto;

import com.github.wkh131.hotelbooking.listing.model.ImmutableLinkedListNode;
import io.grpc.StatusException;

import java.util.Optional;

/**
 * Maps to and from domain model and resource protobuf messages.
 * @param <M> the domain model type corresponding to the protobuf message type.
 * @param <R> the protobuf message type corresponding to the domain model type.
 */
public interface ProtoMapper<M, R> {

    /**
     * Validates and translates the protobuf message to the domain model object.
     * @param proto the message to validate and translate.
     * @param fieldPathOpt the possibly empty (if top level) ordered list of parent fields leading to the
     *                     proto message.
     * @return the domain model object.
     */
    M fromProto(R proto, Optional<ImmutableLinkedListNode<String>> fieldPathOpt) throws StatusException;

    /**
     * Translates the domain model object to the protobuf message.
     * @param rModel the resource domain model object.
     * @return the protobuf message.
     */
    R toProto(M rModel);
}

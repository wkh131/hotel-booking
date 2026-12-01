package com.github.wkh131.hotelbooking.listing.v1.common.dtoproto;

import com.github.wkh131.hotelbooking.listing.model.ImmutableLinkedListNode;

import java.util.Optional;

/**
 * Knows how to create {@link ProtoValidator}s.
 * @param <Message> the protobuf message type.
 */
public interface ProtoValidatorFactory<Message> {
    /**
     * Gets the expert.
     * @param fieldPathOpt the path of fields to the message.
     * @return the expert.
     */
    ProtoValidator<Message> getProtoValidator(Optional<ImmutableLinkedListNode<String>> fieldPathOpt);
}

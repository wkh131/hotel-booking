package com.github.wkh131.hotelbooking.listing.v1.common.dtoproto;

import io.grpc.StatusException;

/**
 * Knows how to validate protobuf messages.
 * @param <Message> the type of the protobuf message.
 */
public interface ProtoValidator<Message> {

    /**
     * Validates the protobuf message.
     * @param proto the protobuf message to validate.
     */
    void validate(Message proto) throws StatusException;
}

package com.github.wkh131.hotelbooking.listing.v1.common.dtoproto;

/**
 * Maps to and from domain model and resource protobuf messages.
 * @param <T> the domain model type corresponding to the protobuf message type.
 * @param <Message> the protobuf message type corresponding to the domain model type.
 */
public interface ProtoMapper<T, Message> {

    /**
     * Validates and translates the protobuf message to the domain model object.
     *
     * @param proto the message to validate and translate.
     * @return the domain model object.
     */
    T fromProto(Message proto);

    /**
     * Translates the domain model object to the protobuf message.
     * @param rModel the resource domain model object.
     * @return the protobuf message.
     */
    Message toProto(T rModel);
}

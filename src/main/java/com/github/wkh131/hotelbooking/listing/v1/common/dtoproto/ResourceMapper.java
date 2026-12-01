package com.github.wkh131.hotelbooking.listing.v1.common.dtoproto;

public interface ResourceMapper<T, Message> extends ProtoMapper<T, Message> {
    Message withName(Message proto, String name);
}

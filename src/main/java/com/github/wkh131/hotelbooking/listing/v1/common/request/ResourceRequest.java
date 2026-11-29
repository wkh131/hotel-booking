package com.github.wkh131.hotelbooking.listing.v1.common.request;

public interface ResourceRequest<R> {
    String getFieldName();

    Resource<R> getResource();
}

package com.github.wkh131.hotelbooking.listing.v1.common.request;

public interface Resource<R> {
    String getName();

    R get();
}

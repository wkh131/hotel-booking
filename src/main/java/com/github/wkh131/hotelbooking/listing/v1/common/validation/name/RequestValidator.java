package com.github.wkh131.hotelbooking.listing.v1.common.validation.name;

public interface RequestValidator<R> {
    void validate(Request<R> request);
}

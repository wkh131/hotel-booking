package com.github.wkh131.hotelbooking.listing.v1.common.validation.name;

// TODO: Use double dispatch for this?
public interface RequestValidator<R> {
    void validate(Request<R> request);
}

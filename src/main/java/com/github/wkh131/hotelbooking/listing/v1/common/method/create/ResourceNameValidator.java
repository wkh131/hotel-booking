package com.github.wkh131.hotelbooking.listing.v1.common.method.create;

public interface ResourceNameValidator {
    boolean validateName(String name);

    boolean validateResourceId(String id);
}

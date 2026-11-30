package com.github.wkh131.hotelbooking.listing.v1.common.validation.name;

import java.util.Optional;

public interface ResourceNameResolver {
    String resolveName(Optional<String> parentNameOpt, String resourceId);
}

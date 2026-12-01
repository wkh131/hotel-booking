package com.github.wkh131.hotelbooking.listing.v1.common.name;

import com.github.wkh131.hotelbooking.listing.model.ImmutableLinkedListNode;

import java.util.Optional;

public interface ResourceNameValidatorFactory {
    ResourceNameValidator getResourceNameValidator(Optional<ImmutableLinkedListNode<String>> fieldPathOpt);
}

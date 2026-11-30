package com.github.wkh131.hotelbooking.listing.v1.common.validation.name;

import com.github.wkh131.hotelbooking.listing.model.ImmutableLinkedListNode;
import io.grpc.Status;
import io.grpc.StatusException;
import org.jspecify.annotations.NonNull;

import java.util.Optional;

/**
 * Default implementation of {@link ResourceNameExpert}.
 * Validates resource id strings conform to RFC-1034 DNS labels and has no upper case letters.
 * Valid characters are in /[a-z][0-9]-/ and length between 4-63.
 * This is the string used in the last part of the resource name.
 */
public class DefaultResourceNameExpert implements ResourceNameExpert {

    public static final int MAX_LENGTH_RESOURCE_NAME = 2048;

    private static final char NAME_SEPARATOR = '/';

    private static final String NAME_FIELD = "name";

    private static final String PARENT_NAME_FIELD = "parent";

    // the collection name of the type of resource that this is an expert in
    private final String collectionName;

    public DefaultResourceNameExpert(String collectionName) {
        this.collectionName = collectionName;
    }

    @Override
    public void validateResourceId(@NonNull String id,
                                   @NonNull ImmutableLinkedListNode<String> fieldPath) throws StatusException {
        if (!isValidResourceId(id)) {
            String path = makeFieldPath(fieldPath);
            String msg = String.format("%s is invalid", path);
            throw Status.INVALID_ARGUMENT.withDescription(msg).asException();
        }
    }

    @Override
    public void validateResourceName(String name,
                                     Optional<ImmutableLinkedListNode<String>> fieldPathOpt) throws StatusException {
        ImmutableLinkedListNode<String> fieldPath = fieldPathOpt.map(f -> f.prepend(NAME_FIELD))
                                                                .orElse(ImmutableLinkedListNode.of(
                                                                        NAME_FIELD));
        validate(name, fieldPath);
    }

    @Override
    public void validateParentResourceName(String parentName,
                                           Optional<ImmutableLinkedListNode<String>> fieldPathOpt) throws StatusException {
        ImmutableLinkedListNode<String> fieldPath = fieldPathOpt.map(f -> f.prepend(PARENT_NAME_FIELD))
                                                                .orElse(ImmutableLinkedListNode.of(
                                                                        PARENT_NAME_FIELD));
        validate(parentName, fieldPath);
    }

    @Override
    public String makeName(Optional<String> parentNameOpt, String resourceId) {
        StringBuilder nameBuilder = new StringBuilder();
        parentNameOpt.ifPresent(p -> {
            nameBuilder.append(p);
            nameBuilder.append(NAME_SEPARATOR);
        });
        nameBuilder.append(collectionName);
        nameBuilder.append(NAME_SEPARATOR);
        nameBuilder.append(resourceId);
        return nameBuilder.toString();
    }

    private static void validate(String name,
                                 @NonNull ImmutableLinkedListNode<String> fieldPath) throws StatusException {
        if (name.isEmpty()) {
            String path = makeFieldPath(fieldPath);
            String msg = String.format("%s is required", path);
            throw Status.INVALID_ARGUMENT.withDescription(msg).asException();
        } else if (name.length() > MAX_LENGTH_RESOURCE_NAME) {
            String path = makeFieldPath(fieldPath);
            String msg = String.format("%s must be at most %d characters long", path,
                    MAX_LENGTH_RESOURCE_NAME);
            throw Status.INVALID_ARGUMENT.withDescription(msg).asException();
        }
    }

    private static String makeFieldPath(@NonNull ImmutableLinkedListNode<String> fieldPath) {
        StringBuilder sb = new StringBuilder();
        fieldPath = fieldPath.reverse();
        while (fieldPath != null) {
            sb.append(fieldPath.item());
            sb.append('.');
            fieldPath = fieldPath.next();
        }
        if (!sb.isEmpty()) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }
}

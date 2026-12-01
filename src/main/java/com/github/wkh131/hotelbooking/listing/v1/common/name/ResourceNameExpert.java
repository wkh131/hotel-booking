package com.github.wkh131.hotelbooking.listing.v1.common.name;

import com.github.wkh131.hotelbooking.listing.model.ImmutableLinkedListNode;
import io.grpc.Status;
import io.grpc.StatusException;
import org.springframework.stereotype.Component;

import java.util.Optional;

public abstract class ResourceNameExpert {

    private static final int MIN_ID_LENGTH_INC = 4;
    private static final int MAX_ID_LENGTH_INC = 63;

    public static final int MAX_LENGTH_RESOURCE_NAME = 2048;

    private static final char NAME_SEPARATOR = '/';

    @Component
    public record DefaultResourceNameValidatorFactory() implements ResourceNameValidatorFactory {

        @Override
        public ResourceNameValidator getResourceNameValidator(Optional<ImmutableLinkedListNode<String>> fieldPathOpt) {
            return new DefaultResourceNameValidator(
                    fieldPathOpt.map(DefaultResourceNameValidatorFactory::makeFieldPath));
        }

        private static String makeFieldPath(ImmutableLinkedListNode<String> fieldPath) {
            StringBuilder sb = new StringBuilder();
            fieldPath = fieldPath.reverse();
            while (fieldPath != null) {
                sb.append(fieldPath.item());
                sb.append('.');
                fieldPath = fieldPath.next();
            }
            // delete extra "." at end
            sb.deleteCharAt(sb.length() - 1);
            return sb.toString();
        }

        private record DefaultResourceNameValidator(Optional<String> fieldPathOpt) implements ResourceNameValidator {
            @Override
            public void validateName(String name) throws StatusException {
                if (name.isEmpty()) {
                    String msg = String.format("%s is required", fieldPathOpt);
                    throw Status.INVALID_ARGUMENT.withDescription(msg).asException();
                } else if (name.length() > MAX_LENGTH_RESOURCE_NAME) {
                    String msg = String.format("%s must be at most %d characters long", fieldPathOpt,
                            MAX_LENGTH_RESOURCE_NAME);
                    throw Status.INVALID_ARGUMENT.withDescription(msg).asException();
                }
            }

            @Override
            public void validateResourceId(String id) throws StatusException {
                if (!isValidResourceId(id)) {
                    String msg = String.format("%s is invalid", fieldPathOpt);
                    throw Status.INVALID_ARGUMENT.withDescription(msg).asException();
                }
            }

            private static boolean isValidResourceId(String id) {
                int n = id.length();
                if (n < MIN_ID_LENGTH_INC || n > MAX_ID_LENGTH_INC) return false;
                if (!Character.isLowerCase(id.charAt(0))) return false;
                if (!Character.isLowerCase(id.charAt(n - 1))) return false;
                for (int i = 1; i < n - 1; i++) {
                    char c = id.charAt(i);
                    if (!(Character.isLowerCase(c) || Character.isDigit(c) || c == '-')) {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    public record DefaultResourceNameResolver(String collectionName) implements ResourceNameResolver {

        @Override
        public String resolveName(Optional<String> parentNameOpt, String resourceId) {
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
    }
}

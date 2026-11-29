package com.github.wkh131.hotelbooking.listing.v1.common.validation;

/**
 * Immutable linked list node.
 * @param next
 * @param item
 */
public record ImmutableLinkedListNode<T>(ImmutableLinkedListNode next, T item) {
    public static ImmutableLinkedListNode of(String item) {
        return new ImmutableLinkedListNode(null, item);
    }
}

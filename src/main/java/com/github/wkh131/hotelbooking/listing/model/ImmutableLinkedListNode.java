package com.github.wkh131.hotelbooking.listing.model;

/**
 * Immutable persistent linked list node. Supports a minimal set of efficient methods to prevent over-copying.
 * @param next the next node in the list.
 * @param item the item stored at this node.
 */
public record ImmutableLinkedListNode<T>(ImmutableLinkedListNode<T> next, T item) {

    /**
     * Initializes a sequence of nodes in the order of the inputs, so the first item will be the first node.
     * @param items the items to store.
     * @return the first node.
     * @param <T> the type of the item being stored.
     */
    public static <T> ImmutableLinkedListNode<T> of(T... items) {
        ImmutableLinkedListNode curr = null;
        for (int i = items.length - 1; i >= 0; i--) {
            curr = new ImmutableLinkedListNode<>(curr, items[i]);
        }
        return curr;
    }

    /**
     * Adds a new node to the head, whose next points to this node, returning the newly created node.
     * Takes O(1) time and creates one new node.
     *
     * @param newItem the item to store in the new node.
     * @return the new node.
     */
    public ImmutableLinkedListNode<T> addFirst(T newItem) {
        return new ImmutableLinkedListNode<>(this, newItem);
    }

    /**
     * Reverses the list, which requires creating O(n) new nodes.
     * @return the reversed list.
     */
    public ImmutableLinkedListNode<T> reverse() {
        ImmutableLinkedListNode<T> curr = next;
        ImmutableLinkedListNode<T> rev = of(item);
        while (curr != null) {
            rev = rev.addFirst(curr.item);
            curr = curr.next;
        }
        return rev;
    }
}

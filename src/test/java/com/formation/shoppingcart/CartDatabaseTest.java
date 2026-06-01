package com.formation.shoppingcart;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

// These two tests operate on shared static state (CartDatabase).
// Neither test clears the database before or after running.
//
// Problem: whichever test runs second will see the item added by the first,
// making count() == 2 instead of the expected 1. One test always fails.
class CartDatabaseTest {
    @Test
    void addApple_countShouldBeOne() {
        CartDatabase.add("Apple");

        assertEquals(1, CartDatabase.count());
    }

    @Test
    void addBanana_countShouldBeOne() {
        CartDatabase.add("Banana");

        assertEquals(1, CartDatabase.count());
    }
}

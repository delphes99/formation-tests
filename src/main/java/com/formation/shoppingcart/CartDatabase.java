package com.formation.shoppingcart;

import java.util.ArrayList;
import java.util.List;

/**
 * Simulates shared external state: a database, a file, a singleton service, etc.
 * The static list is process-wide — every test that touches it sees the same data.
 */
public final class CartDatabase {

    private static final List<String> items = new ArrayList<>();

    private CartDatabase() {
    }

    public static void add(String item) {
        items.add(item);
    }

    public static int count() {
        return items.size();
    }

    public static void clear() {
        items.clear();
    }
}

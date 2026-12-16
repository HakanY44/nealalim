package com.hakany44.nealalim;

import java.util.ArrayList;
import java.util.List;

final class ShoppingListFilter {
    private ShoppingListFilter() {}

    static List<ShoppingItem> byCategory(List<ShoppingItem> items, String category) {
        List<ShoppingItem> result = new ArrayList<>();
        for (ShoppingItem item : items) {
            if (category.equals(item.getCategory())) {
                result.add(item);
            }
        }
        return result;
    }

    static int remainingCount(List<ShoppingItem> items) {
        int remaining = 0;
        for (ShoppingItem item : items) {
            if (!item.isChecked()) {
                remaining++;
            }
        }
        return remaining;
    }
}

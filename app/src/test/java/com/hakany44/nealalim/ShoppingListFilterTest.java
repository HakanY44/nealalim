package com.hakany44.nealalim;

import static org.junit.Assert.assertEquals;

import java.util.Arrays;
import java.util.List;

import org.junit.Test;

public class ShoppingListFilterTest {
    private final List<ShoppingItem> items = Arrays.asList(
            new ShoppingItem(1, "Süt", false, "Market"),
            new ShoppingItem(2, "Ekmek", true, "Market"),
            new ShoppingItem(3, "Domates", false, "Pazar"),
            new ShoppingItem(4, "Eski kayıt", false, null));

    @Test
    public void keepsOnlySelectedCategory() {
        assertEquals(2, ShoppingListFilter.byCategory(items, "Market").size());
        assertEquals(1, ShoppingListFilter.byCategory(items, "Pazar").size());
    }

    @Test
    public void countsUncheckedItems() {
        assertEquals(1, ShoppingListFilter.remainingCount(
                ShoppingListFilter.byCategory(items, "Market")));
    }
}

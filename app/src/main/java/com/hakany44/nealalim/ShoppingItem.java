package com.hakany44.nealalim;

public class ShoppingItem {
    private int id;
    private String name;
    private boolean isChecked;
    private String category;

    public ShoppingItem(int id, String name, boolean isChecked, String category) {
        this.id = id;
        this.name = name;
        this.isChecked = isChecked;
        this.category = category;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isChecked() {
        return isChecked;
    }

    public void setChecked(boolean checked) {
        isChecked = checked;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}

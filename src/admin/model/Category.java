package admin.model;

import java.io.Serializable;

public class Category implements Serializable {
    private final int categoryID;
    private final String categoryName;
    private final String description;

    public Category(int categoryID, String categoryName, String description) {
        this.categoryID   = categoryID;
        this.categoryName = categoryName;
        this.description  = description;
    }

    public int    getCategoryID()   { return categoryID; }
    public String getCategoryName() { return categoryName; }
    public String getDescription()  { return description; }
}
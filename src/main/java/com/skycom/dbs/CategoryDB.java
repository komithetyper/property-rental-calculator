package com.skycom.dbs;

import com.skycom.models.CategoryModel;

public interface CategoryDB {
    public abstract boolean addCategory(CategoryModel categoryModel);
    public abstract CategoryModel viewCategory(String categoryId);
    public abstract boolean deleteCategory(String categoryId);
    public abstract boolean updateCategory(CategoryModel categoryModel);
}

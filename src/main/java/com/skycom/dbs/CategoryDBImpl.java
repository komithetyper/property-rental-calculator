package com.skycom.dbs;

import com.skycom.models.CategoryModel;
import com.skycom.utils.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CategoryDBImpl implements CategoryDB {
    Connection connection = DBConnection.getConnection();

    @Override
    public boolean addCategory(CategoryModel categoryModel) {
        String sqlScript = "INSERT INTO category (category_id, category_name) VALUES (?, ?)";

        try{
            PreparedStatement ps = connection.prepareStatement(sqlScript);
            ps.setString(1, categoryModel.getCategory_id());
            ps.setString(2, categoryModel.getCategory_name());
            ps.executeQuery();

            ps.close();
            return true;
        } catch (Exception e){
            return false;
        }
    }

    @Override
    public CategoryModel viewCategory(String categoryId) {
        CategoryModel categoryModel = null;

        try{
            String sqlScript = "SELECT * FROM category WHERE category_id = ?";
            PreparedStatement ps = connection.prepareStatement(sqlScript);
            ps.setString(1, categoryId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                categoryModel = new CategoryModel();
                categoryModel.setCategory_id(rs.getString("category_id"));
                categoryModel.setCategory_name(rs.getString("category_name"));
            }

            ps.close();
            rs.close();

        } catch(Exception e){
            e.printStackTrace();
        }
        return categoryModel;

    }

    @Override
    public boolean deleteCategory(String categoryId) {
        return false;
    }

    @Override
    public boolean updateCategory(CategoryModel categoryModel) {
        return false;
    }
}

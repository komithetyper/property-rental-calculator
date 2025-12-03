package com.skycom.dbs;

import com.skycom.models.CityModel;
import com.skycom.utils.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CityDBImpl implements CityDBInterface {

    Connection connection = DBConnection.getConnection();

    @Override
    public boolean addCity(CityModel cityModel){
        String sqlScript = "INSERT INTO city (city_id, city_name) VALUES (?, ?)";

        try{
            PreparedStatement ps = connection.prepareStatement(sqlScript);
            ps.setString(1, cityModel.getCity_id());
            ps.setString(2, cityModel.getCity_name());
            ps.executeUpdate();

            ps.close();

            return true;
        }catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<CityModel> allCities(){
        String sqlScript = "SELECT * FROM city";
        List<CityModel> cities = new ArrayList<>();

        try{
            PreparedStatement ps = connection.prepareStatement(sqlScript);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                CityModel city = new CityModel();
                city.setCity_id(rs.getString("city_id"));
                city.setCity_name(rs.getString("city_name"));
                cities.add(city);
            }

            ps.close();
            rs.close();

        }catch (Exception e){
            e.printStackTrace();
        }

        return cities;
    }

    @Override
    public boolean deleteCity(String cityId){
        String sqlScript = "DELETE FROM city WHERE city_id = ?";

        try{
            PreparedStatement ps = connection.prepareStatement(sqlScript);
            ps.setString(1, cityId);
            ps.executeQuery();

            ps.close();

            return true;
        }catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean updateCity(CityModel city){
        String sqlScript = "UPDATE city SET city_name = ? WHERE city_id = ?";

        try{
            PreparedStatement ps = connection.prepareStatement(sqlScript);
            ps.setString(1, city.getCity_name());
            ps.setString(2, city.getCity_id());
            ps.executeQuery();

            ps.close();

            return true;
        } catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

public static void main(String[] args) {

        CityModel cityModel = new CityModel();
        cityModel.setCity_id("1");
        cityModel.setCity_name("Pune");

    CityDBImpl c = new CityDBImpl();
    c.addCity(cityModel);
    c.allCities();

    System.out.println(c.allCities());


}
}

package com.skycom.dbs;

import com.skycom.models.CityModel;
import com.skycom.models.LocationModel;
import com.skycom.utils.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class LocationDBImpl implements LocationDB {
    Connection connection = DBConnection.getConnection();

    @Override
    public boolean addLocation(LocationModel locationModel) {
        String sqlScript = "INSERT INTO location (location_id, location_name, city_id) VALUES (?, ?, ?)";

        try{
            PreparedStatement ps = connection.prepareStatement(sqlScript);
            ps.setString(1, locationModel.getLocation_id());
            ps.setString(2, locationModel.getLocation_name());
            ps.setString(3, locationModel.getCity_id());
            ps.executeUpdate();

            ps.close();

            return true;
        }catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean viewLocation(String location_id) {
        return false;
    }

    @Override
    public boolean deleteLocation(String location_id) {
        return false;
    }

    @Override
    public boolean updateLocation(CityModel city) {
        return false;
    }
}

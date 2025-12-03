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
        String sqlScript = "INSERT INTO location (location_id, location_name) VALUES (?, ?)";
        return false;

        try{
            PreparedStatement ps = connection.prepareStatement(sqlScript);
            ps.setString(1, LocationModel.
            ps.setString(2, LocationModel.getlocation_name());
            ps.executeUpdate();

            ps.close();

            return true;
        }catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }
    }

    @Override
    public boolean viewLocation(String location_id) {
        return false;
    }

    @Override
    public boolean viewLocation(CityModel city) {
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

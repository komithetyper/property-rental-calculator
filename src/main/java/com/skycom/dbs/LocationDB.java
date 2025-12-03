package com.skycom.dbs;

import com.skycom.models.CityModel;
import com.skycom.models.LocationModel;
import com.skycom.utils.DBConnection;
import java.sql.Connection;

public interface LocationDB {
    public abstract boolean addLocation(LocationModel locationModel);
    public abstract boolean viewLocation(String location_id);

    public abstract boolean viewLocation(CityModel city);
    public abstract boolean deleteLocation(String location_id);
    public abstract boolean updateLocation(CityModel city);




}

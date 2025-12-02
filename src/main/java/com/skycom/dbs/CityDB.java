package com.skycom.dbs;

import com.skycom.models.CityModel;
import java.util.List;

interface CityDBInterface{
    public abstract boolean addCity(CityModel cityModel);
    public abstract List<CityModel> allCities();
    public abstract boolean deleteCity(String cityId);
    public abstract boolean updateCity(CityModel cityModel);
}


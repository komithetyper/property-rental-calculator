package com.skycom.Services;

import com.skycom.models.CityModel;

import java.util.List;

public interface CityService {



    interface CityDBInterface{
        public abstract boolean addCity(CityModel cityModel);
        public abstract List<CityModel> allCities();
        public abstract boolean deleteCity(String cityId);
        public abstract boolean updateCity(CityModel cityModel);
    }


}

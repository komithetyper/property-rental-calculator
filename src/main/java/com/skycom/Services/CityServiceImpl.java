package com.skycom.Services;

import com.skycom.models.CityModel;

import java.util.List;

public class CityServiceImpl implements CityService.CityDBInterface{


    @Override
    public boolean addCity(CityModel cityModel) {
        return false;
    }

    @Override
    public List<CityModel> allCities() {
        return List.of();
    }

    @Override
    public boolean deleteCity(String cityId) {
        return false;
    }

    @Override
    public boolean updateCity(CityModel cityModel) {
        return false;
    }
}

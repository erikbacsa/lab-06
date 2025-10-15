package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This is a class that keeps a list of city objects
 */
public class CityList{
    private List<City> cities = new ArrayList<>();


    /**
     *
     * @param city
     * This is a candidate city to add
     *
     */
    public void add(City city){
        if (cities.contains(city)){
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * @return
     *  Return the sorted list
     */
    public List<City> getCities(){
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     *
     * @param city
     * is a city being checked
     * @return
     * return boolean true if city list contains a city
     */
    public boolean hasCity(City city){
        return cities.contains(city);
    }

    /**
     *
     * @param city
     * if city is in cities delete it, otherwise throw exception
     */
    public void delete(City city){
        if (!cities.remove(city)){
            throw new IllegalArgumentException();
        }
    }

    /**
     *
     * @return
     * returns how many cities are in countCities
     */
    public int countCities(){
        return cities.size();
    }
}

package com.example.listycity;

import static org.junit.jupiter.api.Assertions.*;
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertThrows;
//import static org.junit.jupiter.api.Assertions.assertTrue;
//import static org.junit.Assert.*;

import androidx.annotation.NonNull;

import org.jetbrains.annotations.Contract;
import org.junit.Test;

public class CityListTest {

    @NonNull
    private CityList mockCityList() {

        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;

    }

    @Contract(value = "-> new", pure = true)
    @NonNull
    private City mockCity() {
        return new City("Edmonton", "Alberta");
    }

    @Test
    public void testAdd() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.getCities().size());
        City city = new City("Regina", "Saskatchewan");
        cityList.add(city);
        assertEquals(2, cityList.getCities().size());
        assertTrue(cityList.getCities().contains(city));

    }

    @Test
    public void testAddException() {
        CityList cityList = mockCityList();
        City city = new City("Yellowknife", "Northwest Territories");
        cityList.add(city);
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.add(city);
        });
    }


    @Test
    public void testGetCities() {
        CityList cityList = mockCityList();
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));
        City c = new City("Charlottetown", "PEI");
        cityList.add(c);
        //original city should be at position 1
        assertEquals(0, c.compareTo(cityList.getCities().get(0)));
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));
    }

    @Test
    public void testHasCities(){
        CityList citylist = mockCityList();
        City c1 = new City("Edmonton", "Alberta");
        assertTrue(citylist.hasCity(c1));
        assertTrue(citylist.hasCity(mockCity()));
    }

    @Test
    public void testDelete(){
        CityList citylist = mockCityList();
        citylist.delete(mockCity());
        assertFalse(citylist.hasCity(mockCity()));

        City c1 = new City("Small", "Province");
        citylist.add(c1);
        assertThrows(IllegalArgumentException.class, () -> citylist.delete(mockCity()));
    }

    @Test
    public void testCountCities(){
        CityList citylist = mockCityList();
        assertEquals(1, citylist.countCities());

        citylist.add(new City("Edmonton1", "Alberta1"));
        assertEquals(2, citylist.countCities());

    }

}

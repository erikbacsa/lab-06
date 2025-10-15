package com.example.listycity;

import java.util.Objects;

/**
 * This is a class that defines a city
 */
public class City implements Comparable<City> {

    private String city;
    private String province;

    City(String city, String province) {
        this.city = city;
        this.province = province;
    }


    public String getCityName() {
        return this.city;
    }

    public String getProvinceName() {
        return this.province;
    }


    @Override
    /**
     * This method compares cities based on city name field
     * @return -1 if the caller is greater than the called method
     */
    public int compareTo(City other) {
        return this.city.compareTo(other.getCityName());
    }

    @Override
    /**
     * This method checks if two city objects are equal
     */
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof City)) {
            return false;
        }

        City other = (City) o;
        return city.equals(other.getCityName()) && province.equals(other.getProvinceName());
    }

    @Override
    /**
     * Read it's good to override hashcode too
     * @return int hashcode for city, province
     */
    public int hashCode(){
        return Objects.hash(city,province);
    }
}

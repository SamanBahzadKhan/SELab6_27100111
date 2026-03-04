package com.example.listycity;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable<City> {

    /** The name of the city */
    private String city;

    /** The province the city belongs to */
    private String province;

    /**
     * Constructor for City
     * @param city The name of the city
     * @param province The province the city is in
     */
    City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Returns the city name
     * @return city name
     */
    String getCityName() {
        return this.city;
    }

    /**
     * Returns the province name
     * @return province name
     */
    String getProvinceName() {
        return this.province;
    }


    @Override
    public int compareTo(City other) {
        return this.city.compareTo(other.getCityName());
    }
}
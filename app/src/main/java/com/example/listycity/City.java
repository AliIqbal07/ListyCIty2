package com.example.listycity;

import java.util.Objects;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable<City> {
    private String city;
    private String province;

    /**
     * Constructor for the City class.
     * @param city The name of the city.
     * @param province The name of the province.
     */
    public City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Returns the name of the city.
     * @return String representing the city name.
     */
    public String getCityName() {
        return this.city;
    }

    /**
     * Returns the name of the province.
     * @return String representing the province name.
     */
    public String getProvinceName() {
        return this.province;
    }

    @Override
    public int compareTo(City o) {
        return this.city.compareTo(o.getCityName());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        City city1 = (City) o;
        return Objects.equals(city, city1.city) &&
                Objects.equals(province, city1.province);
    }

    @Override
    public int hashCode() {
        return Objects.hash(city, province);
    }
}
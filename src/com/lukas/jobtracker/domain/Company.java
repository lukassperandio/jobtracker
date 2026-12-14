package com.lukas.jobtracker.domain;

public class Company {

    private final String name;
    private final String country;
    private final String city;

    public Company(String name, String country, String city){
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name is required");
        }
        if (country == null || country.isBlank()) {
            throw new IllegalArgumentException("Country is required");
        }
        this.name = name;
        this.country = country;
        this.city = city;
    }

    public String getName() {
        return name;
    }
    public String getCountry() {
        return country;
    }
    public String getCity() {
        return city;
    }
}

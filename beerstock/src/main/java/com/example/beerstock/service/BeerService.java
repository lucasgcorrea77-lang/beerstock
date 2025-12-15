package com.example.beerstock.service;

import java.util.ArrayList;
import java.util.List;

import com.example.beerstock.model.Beer;

public class BeerService {

    private List<Beer> beers = new ArrayList<>();

    public Beer create(String name, int quantity) {
        Beer beer = new Beer(name, quantity);
        beers.add(beer);
        return beer;
    }

    public List<Beer> list() {
        return beers;
    }

    public Beer findByName(String name) {
        for (Beer beer : beers) {
            if (beer.getName().equalsIgnoreCase(name)) {
                return beer;
            }
        }
        return null;
    }

    public boolean delete(String name) {
        Beer beer = findByName(name);
        if (beer != null) {
            beers.remove(beer);
            return true;
        }
        return false;
    }
}

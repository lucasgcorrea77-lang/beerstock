package com.example.beerstock.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.beerstock.model.Beer;
import com.example.beerstock.service.BeerService;

@RestController
@RequestMapping("/beers")
public class BeerController {

    private BeerService service = new BeerService();

    @PostMapping
    public Beer create(@RequestBody Beer beer) {
        return service.create(beer.getName(), beer.getQuantity());
    }

    @GetMapping
    public List<Beer> list() {
        return service.list();
    }

    @GetMapping("/{name}")
    public Beer findByName(@PathVariable String name) {
        return service.findByName(name);
    }

    @DeleteMapping("/{name}")
    public void delete(@PathVariable String name) {
        service.delete(name);
    }
}

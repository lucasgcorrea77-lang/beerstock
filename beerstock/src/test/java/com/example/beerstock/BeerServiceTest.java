package com.example.beerstock;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.example.beerstock.service.BeerService;

public class BeerServiceTest {

    @Test
    void deveCriarCerveja() {
        BeerService service = new BeerService();

        var beer = service.create("Skol", 10);

        assertEquals("Skol", beer.getName());
        assertEquals(10, beer.getQuantity());
    }

    @Test
    void deveListarCervejas() {
        BeerService service = new BeerService();

        service.create("Skol", 10);
        service.create("Brahma", 5);

        assertEquals(2, service.list().size());
    }

    @Test
    void deveBuscarPorNome() {
        BeerService service = new BeerService();
        service.create("Heineken", 8);

        var beer = service.findByName("Heineken");

        assertNotNull(beer);
    }

    @Test
    void deveDeletarCerveja() {
        BeerService service = new BeerService();
        service.create("Budweiser", 6);

        boolean deleted = service.delete("Budweiser");

        assertTrue(deleted);
    }
}

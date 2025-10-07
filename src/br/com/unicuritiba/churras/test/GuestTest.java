package br.com.unicuritiba.churras.test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

import br.com.unicuritiba.churras.models.Guest;

class GuestTest {

    @Test
    void testInstance() {
        Guest guest = new Guest("Diego");
        assertEquals(guest.getName(), "Diego");
        assertNull(guest.getItems());
    }
    
    @Test
    void testInstanceList() {
        Guest guest = new Guest("Lucas");
        assertEquals(guest.getItems(), null);
        
        ArrayList<String> items = new ArrayList<>();
        items.add("Refrigerante");

        guest.setItems(items);
        assertEquals(guest.getItems(), items);
    }

    @Test
    void testNomeItems() {
        ArrayList<String> items = new ArrayList<>();
        items.add("Carne");
        items.add("Refrigerante");

        Guest guest = new Guest("Aldair", items);
        assertEquals("Aldair", guest.getName());
        assertEquals(items, guest.getItems());
    }

    @Test
    void testSetName() {
        Guest guest = new Guest("João");
        guest.setName("João");
        assertEquals("João", guest.getName());
    }
}

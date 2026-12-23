package ems.config;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class ConfigurationTest {

    @Test
    void getInstanceRetourneToujoursLaMemeInstance() {
        Configuration c1 = Configuration.getInstance();
        Configuration c2 = Configuration.getInstance();
        assertSame(c1, c2);   // c1 et c2 doivent être LE MÊME objet
    }

    @Test
    void laDeviseEstTND() {
        assertEquals("TND", Configuration.getInstance().getDevise());
    }
}
package org.openjfx;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ListeNiveauxTest {

    private ListeNiveaux listeNiveaux;

    @BeforeEach
    void setUp() {
        listeNiveaux = new ListeNiveaux();
    }

    @Test
    void testConstructor() {
        assertNotNull(listeNiveaux);
        assertEquals(10, listeNiveaux.getSize());
    }

    @Test
    void testGetSize() {
        assertEquals(10, listeNiveaux.getSize());
    }

    @Test
    void testOutOfBoundsAccess() {
        assertThrows(IndexOutOfBoundsException.class, () -> {
            listeNiveaux.getNiveaux(10);
        });
    }
}

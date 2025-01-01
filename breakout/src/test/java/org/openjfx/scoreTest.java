package org.openjfx;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertTrue;


import java.util.List;

 class scoreTest {

    @Test
    void testAjoutScores() {
        List<Integer> scores = Score.ajoutScores();
        assertNotNull(scores, "La liste des scores ne doit pas être nulle");
        assertTrue(scores.size() > 0, "Il doit y avoir au moins un score");
    }

}

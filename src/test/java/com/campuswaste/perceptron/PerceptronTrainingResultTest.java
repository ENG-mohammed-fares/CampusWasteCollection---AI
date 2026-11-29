package com.campuswaste.perceptron;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerceptronTrainingResultTest {

    private static PerceptronModel model() {
        return new PerceptronModel(new double[] {1.0, 2.0, 3.0}, -1.0);
    }

    @Test
    void storesModelEpochsAndConvergenceStatus() {
        PerceptronModel model = model();
        PerceptronTrainingResult result = new PerceptronTrainingResult(model, 7, true);

        assertEquals(model, result.model());
        assertEquals(7, result.epochsCompleted());
        assertTrue(result.converged());
    }

    @Test
    void storesNotConvergedStatus() {
        PerceptronTrainingResult result = new PerceptronTrainingResult(model(), 7, false);

        assertFalse(result.converged());
    }

    @Test
    void rejectsNullModel() {
        assertThrows(NullPointerException.class, () -> new PerceptronTrainingResult(null, 1, true));
    }

    @Test
    void rejectsNonPositiveEpochCount() {
        assertThrows(IllegalArgumentException.class, () -> new PerceptronTrainingResult(model(), 0, true));
        assertThrows(IllegalArgumentException.class, () -> new PerceptronTrainingResult(model(), -1, false));
    }
}

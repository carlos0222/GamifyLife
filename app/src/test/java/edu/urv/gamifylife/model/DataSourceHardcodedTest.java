package edu.urv.gamifylife.model;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class DataSourceHardcodedTest {

    @Test
    public void allSectionsHaveObjectivesAndCanBeRecalculated() {
        DataSource dataSource = DataSourceFactory.getDataSource(
                DataSource.DataSourceType.HARDCODED);
        dataSource.loadModel();

        assertEquals(3, dataSource.getSections().size());

        for (ModSection section : dataSource.getSections()) {
            assertFalse(section.objectives.isEmpty());
            assertEquals(0.0, dataSource.Recalculate(section.id), 0.0);

            for (ModObjective objective : section.objectives) {
                if (objective.type == ModObjective.ObjType.YES_NO) {
                    objective.b_value = true;
                } else if (objective.type == ModObjective.ObjType.NUMBER) {
                    objective.act_value = objective.max_value;
                }
            }

            assertEquals(100.0, dataSource.Recalculate(section.id), 0.0);
        }

        assertTrue(dataSource.getObjectives("1").size() > 0);
        assertTrue(dataSource.getObjectives("2").size() > 0);
        assertTrue(dataSource.getObjectives("3").size() > 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void recalculatingUnknownSectionFailsClearly() {
        DataSource dataSource = DataSourceFactory.getDataSource(
                DataSource.DataSourceType.HARDCODED);
        dataSource.loadModel();

        dataSource.Recalculate("unknown");
    }
}

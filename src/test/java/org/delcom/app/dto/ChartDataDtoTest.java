package org.delcom.app.dto;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ChartDataDtoTest {

    @Test
    void testChartData() {
        // Test Constructor
        ChartDataDto chartData = new ChartDataDto("Januari", 50L);

        assertEquals("Januari", chartData.getLabel());
        assertEquals(50L, chartData.getValue());
    }
}
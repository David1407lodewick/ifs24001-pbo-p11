package org.delcom.app.dto;

public class ChartDataDto {
    private String label; // Misal: "Januari", "Februari" atau "Seminar", "Workshop"
    private Long value;   // Jumlahnya: 10, 25, dll

    public ChartDataDto(String label, Long value) {
        this.label = label;
        this.value = value;
    }

    // Getters
    public String getLabel() { return label; }
    public Long getValue() { return value; }
}
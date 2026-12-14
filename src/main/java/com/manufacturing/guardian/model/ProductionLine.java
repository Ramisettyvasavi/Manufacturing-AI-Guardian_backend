package com.manufacturing.guardian.model;

import jakarta.persistence.*;

@Entity
@Table(name = "production_lines")
public class ProductionLine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String lineName;
    private String machineStatus;
    private double downtimeHours;
    private double materialAvailability;
    private double defectRate;
    private double workforceAvailability;
    private boolean escalated;

    public ProductionLine() {}

    public ProductionLine(String lineName, String machineStatus, double downtimeHours,
                          double materialAvailability, double defectRate,
                          double workforceAvailability, boolean escalated) {
        this.lineName = lineName;
        this.machineStatus = machineStatus;
        this.downtimeHours = downtimeHours;
        this.materialAvailability = materialAvailability;
        this.defectRate = defectRate;
        this.workforceAvailability = workforceAvailability;
        this.escalated = escalated;
    }

    public Long getId() { return id; }
    public String getLineName() { return lineName; }
    public String getMachineStatus() { return machineStatus; }
    public double getDowntimeHours() { return downtimeHours; }
    public double getMaterialAvailability() { return materialAvailability; }
    public double getDefectRate() { return defectRate; }
    public double getWorkforceAvailability() { return workforceAvailability; }
    public boolean isEscalated() { return escalated; }

    public void setId(Long id) { this.id = id; }
    public void setLineName(String lineName) { this.lineName = lineName; }
    public void setMachineStatus(String machineStatus) { this.machineStatus = machineStatus; }
    public void setDowntimeHours(double downtimeHours) { this.downtimeHours = downtimeHours; }
    public void setMaterialAvailability(double materialAvailability) { this.materialAvailability = materialAvailability; }
    public void setDefectRate(double defectRate) { this.defectRate = defectRate; }
    public void setWorkforceAvailability(double workforceAvailability) { this.workforceAvailability = workforceAvailability; }
    public void setEscalated(boolean escalated) { this.escalated = escalated; }
}

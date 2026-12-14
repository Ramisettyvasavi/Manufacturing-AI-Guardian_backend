package com.manufacturing.guardian.service;

import com.manufacturing.guardian.model.ProductionLine;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class RiskAssessmentService {

    public Map<String, Object> assess(ProductionLine line) {
        double downtime = clamp(line.getDowntimeHours() / 8.0 * 100.0);
        double material = clamp(100.0 - line.getMaterialAvailability());
        double quality = clamp(line.getDefectRate() / 10.0 * 100.0);
        double workforce = clamp(100.0 - line.getWorkforceAvailability());

        int score = (int) Math.round(
                downtime * 0.35 + material * 0.25 + quality * 0.25 + workforce * 0.15);

        String level = score >= 65 ? "HIGH" : score >= 35 ? "MEDIUM" : "LOW";
        List<String> factors = new ArrayList<>();
        if (line.getDowntimeHours() >= 3) factors.add("Machine downtime is elevated");
        if (line.getMaterialAvailability() < 70) factors.add("Material availability is below 70%");
        if (line.getDefectRate() >= 4) factors.add("Quality defect rate is above 4%");
        if (line.getWorkforceAvailability() < 80) factors.add("Workforce availability is below 80%");
        if (factors.isEmpty()) factors.add("No major threshold breach; continue routine monitoring");

        String rootCause;
        if (line.getDowntimeHours() >= 5) rootCause = "Likely machine reliability or maintenance issue";
        else if (line.getMaterialAvailability() < 60) rootCause = "Likely material shortage or supplier delay";
        else if (line.getDefectRate() >= 6) rootCause = "Likely process variation or quality-control issue";
        else if (line.getWorkforceAvailability() < 70) rootCause = "Likely staffing or shift coverage constraint";
        else rootCause = "Combined operational factors; supervisor review recommended";

        String impact = score >= 65
                ? "High risk of missed production targets, delivery delays and additional operating cost."
                : score >= 35
                ? "Moderate risk of reduced throughput or schedule slippage if conditions continue."
                : "Low immediate business impact; maintain normal monitoring.";

        List<String> actions = new ArrayList<>();
        if (line.getDowntimeHours() >= 3) actions.add("Ask maintenance to inspect the affected machine and confirm recovery time.");
        if (line.getMaterialAvailability() < 70) actions.add("Check incoming purchase orders and arrange alternate material if needed.");
        if (line.getDefectRate() >= 4) actions.add("Increase sample inspection and verify the last process settings.");
        if (line.getWorkforceAvailability() < 80) actions.add("Review shift coverage and reassign trained operators.");
        if (actions.isEmpty()) actions.add("Continue monitoring the line and review the next shift report.");

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("id", line.getId());
        result.put("lineName", line.getLineName());
        result.put("machineStatus", line.getMachineStatus());
        result.put("riskScore", score);
        result.put("riskLevel", level);
        result.put("contributingFactors", factors);
        result.put("likelyRootCause", rootCause);
        result.put("businessImpact", impact);
        result.put("recommendedActions", actions);
        result.put("escalated", line.isEscalated());
        result.put("metrics", Map.of(
                "downtimeHours", line.getDowntimeHours(),
                "materialAvailabilityPercent", line.getMaterialAvailability(),
                "defectRatePercent", line.getDefectRate(),
                "workforceAvailabilityPercent", line.getWorkforceAvailability()
        ));
        return result;
    }

    private double clamp(double value) {
        return Math.max(0, Math.min(100, value));
    }
}

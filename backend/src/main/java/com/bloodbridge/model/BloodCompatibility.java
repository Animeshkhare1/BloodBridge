package com.bloodbridge.model;

import java.util.*;

/**
 * BloodCompatibility — core matching logic.
 * Encapsulates all blood group compatibility rules.
 */
public class BloodCompatibility {

    // Map: donor blood group → list of blood groups it can donate to
    private static final Map<String, List<String>> COMPATIBILITY_MAP = new HashMap<>();

    static {
        COMPATIBILITY_MAP.put("O-",  Arrays.asList("O-", "O+", "A-", "A+", "B-", "B+", "AB-", "AB+"));
        COMPATIBILITY_MAP.put("O+",  Arrays.asList("O+", "A+", "B+", "AB+"));
        COMPATIBILITY_MAP.put("A-",  Arrays.asList("A-", "A+", "AB-", "AB+"));
        COMPATIBILITY_MAP.put("A+",  Arrays.asList("A+", "AB+"));
        COMPATIBILITY_MAP.put("B-",  Arrays.asList("B-", "B+", "AB-", "AB+"));
        COMPATIBILITY_MAP.put("B+",  Arrays.asList("B+", "AB+"));
        COMPATIBILITY_MAP.put("AB-", Arrays.asList("AB-", "AB+"));
        COMPATIBILITY_MAP.put("AB+", Arrays.asList("AB+"));
    }

    /**
     * Check if a donor with donorBloodGroup can donate to someone needing requestedBloodGroup
     */
    public static boolean isCompatible(String donorBloodGroup, String requestedBloodGroup) {
        List<String> canDonateTo = COMPATIBILITY_MAP.get(donorBloodGroup.toUpperCase());
        if (canDonateTo == null) return false;
        return canDonateTo.contains(requestedBloodGroup.toUpperCase());
    }

    /**
     * Get all compatible donor blood groups for a given requested group
     */
    public static List<String> getCompatibleDonorGroups(String requestedBloodGroup) {
        List<String> compatible = new ArrayList<>();
        for (Map.Entry<String, List<String>> entry : COMPATIBILITY_MAP.entrySet()) {
            if (entry.getValue().contains(requestedBloodGroup.toUpperCase())) {
                compatible.add(entry.getKey());
            }
        }
        return compatible;
    }

    public static List<String> getAllBloodGroups() {
        return Arrays.asList("A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-");
    }
}

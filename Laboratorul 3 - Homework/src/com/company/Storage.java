package com.company;

public interface Storage {
    int getStorageCapacity();

    default String getStorageCapacityInOtherUnits() {
        int capacity = getStorageCapacity();
        String capacityInOtherUnits = "GB = " + String.valueOf(capacity) + "\n";

        capacityInOtherUnits = capacityInOtherUnits + "Byte = " + String.valueOf(capacity*1024*1024*1024) + "\n";
        capacityInOtherUnits = capacityInOtherUnits + "MB = " + String.valueOf(capacity*1024) + "\n";
        capacityInOtherUnits = capacityInOtherUnits + "KB = " + String.valueOf(capacity*1024*1024) + "\n";

        return capacityInOtherUnits;
    }
}


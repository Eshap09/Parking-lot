package org.example.model.ParkingStrategy;

import org.example.model.Car;
import org.example.model.ParkingLot;
import org.example.model.Slot;

public interface ParkingStrategy {
    public void addSlot(Integer slotNumber);
    public void removeSlot(Integer slotNumber);
    public Integer getNextSlot();
}

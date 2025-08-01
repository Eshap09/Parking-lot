package org.example.model.ParkingStrategy;

import java.util.TreeSet;

public class NaturalParkingStrategy implements ParkingStrategy{
    TreeSet<Integer> slotTreeSet;

    public NaturalParkingStrategy() {
        this.slotTreeSet = new TreeSet<>();
    }

    @Override
    public void addSlot(Integer slotNumber) {
        this.slotTreeSet.add(slotNumber);
    }

    @Override
    public void removeSlot(Integer slotNumber) {
        this.slotTreeSet.remove(slotNumber);
    }

    @Override
    public Integer getNextSlot() {
        if(slotTreeSet.isEmpty()){
//            throw new NoFreeSlotAvailableException();
        }
        return this.slotTreeSet.first();
    }
}

package org.example.commands;

import org.example.model.Command;
import org.example.model.Slot;
import org.example.service.ParkingLotService;

import java.util.List;
import java.util.Optional;

public class SlotForRegNumberCommandExecuter extends CommandExecuter{
    public static String COMMAND_NAME = "slot_number_for_registration_number";
    public SlotForRegNumberCommandExecuter(ParkingLotService parkingLotService) {
        super(parkingLotService);
    }

    @Override
    public boolean validate(Command command) {
        return command.getParams().size() == 1;
    }

    @Override
    public void execute(Command command) {
        final List<Slot> occupiedSlots = parkingLotService.getOccupiedSlots();
        final String regNumberToFind = command.getParams().get(0);
        final Optional<Slot> foundSlot = occupiedSlots.stream()
                .filter(slot -> slot.getParkedCar().getRegistrationNumber().equals(regNumberToFind))
                .findFirst();
        if(foundSlot.isPresent()){
            System.out.println(foundSlot.get().getSlotNumber().toString());
        }
        else {
            System.out.println("No such slot");
        }
    }
}

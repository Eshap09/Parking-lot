package org.example.commands;

import org.example.model.Car;
import org.example.model.Command;
import org.example.model.Slot;
import org.example.service.ParkingLotService;

import java.util.List;

public class StatusCommandExecuter extends CommandExecuter{
    public static String COMMAND_NAME = "status";

    public StatusCommandExecuter(ParkingLotService parkingLotService) {
        super(parkingLotService);
    }

    @Override
    public boolean validate(Command command) {
        return command.getParams().isEmpty();
    }

    @Override
    public void execute(Command command) {
        final List<Slot> occupiedSlots = parkingLotService.getOccupiedSlots();
        if (occupiedSlots.isEmpty()) {
            System.out.println("empty lot");
            return;
        }

        for (Slot slot : occupiedSlots) {
            final Car parkedCar = slot.getParkedCar();
            final String slotNumber = slot.getSlotNumber().toString();

            System.out.println(slotNumber +
                    " " + parkedCar.getRegistrationNumber() + "  " + parkedCar.getColor());
        }
    }
}

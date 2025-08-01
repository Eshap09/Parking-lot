package org.example.commands;

import org.example.model.Command;
import org.example.model.Slot;
import org.example.service.ParkingLotService;

import java.util.List;
import java.util.stream.Collectors;

public class ColorToSlotNumberCommandExecuter extends CommandExecuter{
    public static String COMMAND_NAME = "slot_numbers_for_cars_with_colour";
    public ColorToSlotNumberCommandExecuter(ParkingLotService parkingLotService) {
        super(parkingLotService);
    }

    @Override
    public boolean validate(Command command) {
        return command.getParams().size() == 1;
    }

    @Override
    public void execute(Command command) {
        final List<Slot> slotsForColor = parkingLotService.getSlotsForColor(command.getParams().get(0));
        if(slotsForColor.isEmpty()){
            System.out.println("No Car found with search criteria");
        } else {
            final String result = slotsForColor.stream()
                    .map(slot -> slot.getParkedCar().toString())
                    .collect(Collectors.joining(", "));
            System.out.println(result);
        }
    }
}

package org.example.commands;


import org.example.model.Command;
import org.example.model.ParkingLot;
import org.example.model.ParkingStrategy.NaturalParkingStrategy;
import org.example.service.ParkingLotService;
import org.example.validator.IntegerValidator;

import java.util.List;

public class CreateParkingLotCommandExecutor extends CommandExecuter {
    public static String COMMAND_NAME = "create_parking_lot";
    public CreateParkingLotCommandExecutor(ParkingLotService parkingLotService) {
        super(parkingLotService);
    }
    @Override
    public boolean validate(final Command command) {
        final List<String> params = command.getParams();
        if (params.size() != 1) {
            return false;
        }
        return IntegerValidator.isInteger(params.get(0));
    }


    @Override
    public void execute(Command command) {
        final int parkingLotCapacity = Integer.parseInt(command.getParams().get(0));
        final ParkingLot parkingLot = new ParkingLot(parkingLotCapacity);
        parkingLotService.createParkingLot(parkingLot, new NaturalParkingStrategy());
        System.out.println("Created a parking lot with " + parkingLot.getCapacity() + " slots");
    }
}

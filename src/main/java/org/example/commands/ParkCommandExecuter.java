package org.example.commands;

import org.example.model.Car;
import org.example.model.Command;
import org.example.service.ParkingLotService;

public class ParkCommandExecuter extends CommandExecuter{
    public static String COMMAND_NAME = "park";
    public ParkCommandExecuter(ParkingLotService parkingLotService) {
        super(parkingLotService);
    }

    @Override
    public boolean validate(Command command) {
        return command.getParams().size() == 2;
    }

    @Override
    public void execute(Command command) {
        final Car car = new Car(command.getParams().get(0), command.getParams().get(1));
        try {
            final Integer slot = parkingLotService.park(car);
            System.out.println("Allocated slot number: " + slot);
        } catch (Exception exception) {
//            ();outputPrinter.parkingLotFull
        }
    }
}

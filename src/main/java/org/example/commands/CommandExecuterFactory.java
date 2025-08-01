package org.example.commands;

import org.example.model.Command;
import org.example.service.ParkingLotService;

import java.util.HashMap;
import java.util.Map;

public class CommandExecuterFactory {
    private Map<String, CommandExecuter> commands = new HashMap<>();

    public CommandExecuterFactory(final ParkingLotService parkingLotService){
        commands.put(
                CreateParkingLotCommandExecutor.COMMAND_NAME,
                new CreateParkingLotCommandExecutor(parkingLotService));
        commands.put(
                ParkCommandExecuter.COMMAND_NAME,
                new ParkCommandExecuter(parkingLotService));
        commands.put(
                ExitCommandExecutor.COMMAND_NAME,
                new ExitCommandExecutor(parkingLotService));
        commands.put(
                StatusCommandExecuter.COMMAND_NAME,
                new StatusCommandExecuter(parkingLotService));
        commands.put(
                ColorToRegNumberCommandExecuter.COMMAND_NAME,
                new ColorToRegNumberCommandExecuter(parkingLotService));
        commands.put(
                ColorToSlotNumberCommandExecuter.COMMAND_NAME,
                new ColorToSlotNumberCommandExecuter(parkingLotService));
        commands.put(
                SlotForRegNumberCommandExecuter.COMMAND_NAME,
                new SlotForRegNumberCommandExecuter(parkingLotService));
        commands.put(
                LeaveCommandExecuter.COMMAND_NAME,
                new LeaveCommandExecuter(parkingLotService));
    }

    public CommandExecuter getCommandExecuter(final Command command){
        final CommandExecuter commandExecuter = commands.get(command.getCommandName());
        if(commandExecuter == null){
//            throw new InvalidCommandException();
        }
        return commandExecuter;
    }


}

package org.firstinspires.ftc.teamcode.Commands.TeleopCommands;

import com.arcrobotics.ftclib.command.InstantCommand;
import com.arcrobotics.ftclib.command.SequentialCommandGroup;
import com.arcrobotics.ftclib.command.WaitCommand;

import org.firstinspires.ftc.teamcode.Commands.Intake.IntakeGrabberCommand;
import org.firstinspires.ftc.teamcode.Subsystems.IntakeSubsystem;

public class IntakeAutoPickCommand extends SequentialCommandGroup {

    public IntakeAutoPickCommand(IntakeSubsystem intake){
        addCommands(
                new InstantCommand(()->{intake.setClaw(1);}),
                new IntakeGrabberCommand(intake, IntakeGrabberCommand.Positions.PICK)
        );
        addRequirements();
    }
}

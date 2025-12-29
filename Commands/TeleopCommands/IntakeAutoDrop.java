package org.firstinspires.ftc.teamcode.Commands.TeleopCommands;

import com.arcrobotics.ftclib.command.InstantCommand;
import com.arcrobotics.ftclib.command.SequentialCommandGroup;
import com.arcrobotics.ftclib.command.WaitCommand;

import org.firstinspires.ftc.teamcode.Commands.Intake.IntakeGrabberCommand;
import org.firstinspires.ftc.teamcode.Commands.Intake.IntakeSliderCommand;
import org.firstinspires.ftc.teamcode.Subsystems.IntakeSubsystem;

public class IntakeAutoDrop extends SequentialCommandGroup {

    public IntakeAutoDrop(IntakeSubsystem intake){
        addCommands(
                new IntakeGrabberCommand(intake, IntakeGrabberCommand.Positions.DROP),
                new InstantCommand(intake::openClaw)
        );
        addRequirements();
    }
}

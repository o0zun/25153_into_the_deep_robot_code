package org.firstinspires.ftc.teamcode.Commands.TeleopCommands;

import com.arcrobotics.ftclib.command.InstantCommand;
import com.arcrobotics.ftclib.command.ParallelCommandGroup;
import com.arcrobotics.ftclib.command.SequentialCommandGroup;
import com.arcrobotics.ftclib.command.WaitCommand;

import org.firstinspires.ftc.teamcode.Commands.Arm.ArmCommand;
import org.firstinspires.ftc.teamcode.Commands.Grabber.GrabberPositionCommand;
import org.firstinspires.ftc.teamcode.Commands.Intake.IntakeGrabberCommand;
import org.firstinspires.ftc.teamcode.Commands.Intake.IntakeSliderCommand;
import org.firstinspires.ftc.teamcode.Subsystems.ArmSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.GrabberSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.Utils.DrivetrainConstants;

public class TransferCommand extends SequentialCommandGroup {

    public TransferCommand(IntakeSubsystem intakeSubsystem, GrabberSubsystem grabberSubsystem, ArmSubsystem armSubsystem){
        addCommands(
                new ArmCommand(armSubsystem,0),
                new IntakeGrabberCommand(intakeSubsystem, IntakeGrabberCommand.Positions.TRANSFER),
                new IntakeSliderCommand(intakeSubsystem, 430),
                new GrabberPositionCommand(grabberSubsystem, GrabberPositionCommand.Positions.TRANSFER),
                new WaitCommand(1000),
                new InstantCommand(grabberSubsystem::closeClaw),
                new InstantCommand(intakeSubsystem::openClaw),
                new WaitCommand(300),
                new InstantCommand(()->{
                    intakeSubsystem.setClaw(0.5);
                }),
                new GrabberPositionCommand(grabberSubsystem, GrabberPositionCommand.Positions.BASKET),
                new IntakeGrabberCommand(intakeSubsystem, IntakeGrabberCommand.Positions.START),
                new InstantCommand(()->{
                    DrivetrainConstants.Max_Auto_Speed_X = 0.25;
                    DrivetrainConstants.Max_Auto_Speed_Y = 0.25;
                    DrivetrainConstants.Max_Auto_Speed_Yaw = 0.3;
                }),
                new ParallelCommandGroup(
                        new ArmCommand(armSubsystem, 2900),
                        new IntakeSliderCommand(intakeSubsystem, 0)
                )

        );
        addRequirements(intakeSubsystem, grabberSubsystem, armSubsystem);
    }
}

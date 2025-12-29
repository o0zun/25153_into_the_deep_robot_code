package org.firstinspires.ftc.teamcode.Commands.AutoCommands;

import com.arcrobotics.ftclib.command.InstantCommand;
import com.arcrobotics.ftclib.command.ParallelCommandGroup;
import com.arcrobotics.ftclib.command.SequentialCommandGroup;
import com.arcrobotics.ftclib.command.WaitCommand;
import com.qualcomm.hardware.sparkfun.SparkFunOTOS;

import org.firstinspires.ftc.teamcode.Commands.Arm.ArmCommand;
import org.firstinspires.ftc.teamcode.Commands.Drivetrain.DriveToPoseCommand;
import org.firstinspires.ftc.teamcode.Commands.Grabber.GrabberPositionCommand;
import org.firstinspires.ftc.teamcode.Subsystems.ArmSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.Subsystems.GrabberSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.Odometry;

public class GrabGoPlaceCommand extends SequentialCommandGroup {
    public GrabGoPlaceCommand(Drivetrain drivetrain, GrabberSubsystem grabber, ArmSubsystem arm, Odometry odometry, SparkFunOTOS.Pose2D p1, SparkFunOTOS.Pose2D p2){
        addCommands(
                // GO AND GRAB HUMAN PLAYER SPECIMEN FIRST
                new ParallelCommandGroup(
                        new DriveToPoseCommand(drivetrain, odometry, p1.x, p1.y,p1.h),
                        new GrabberPositionCommand(grabber, GrabberPositionCommand.Positions.PICK)
                ),
                new WaitCommand(500),
                new InstantCommand(grabber::closeClaw),
                new WaitCommand(500),
                // GO TO HIGH-BAR SECOND
                new ParallelCommandGroup(
                        new DriveToPoseCommand(drivetrain, odometry,p2.x, p2.y,p2.h),
                        new ArmCommand(arm, 0),
                        new GrabberPositionCommand(grabber, GrabberPositionCommand.Positions.HIGH_BAR)

                ),
                new WaitCommand(250),
                // PLACE 2ND SPECIMEN TO HIGH BAR
                new ArmCommand(arm, 885).withTimeout(2000),
                new InstantCommand(grabber::openClaw),
                new WaitCommand(100),
                new ArmCommand(arm, 0)

        );
        addRequirements();
    }
}

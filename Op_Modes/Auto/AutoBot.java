package org.firstinspires.ftc.teamcode.Op_Modes.Auto;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.arcrobotics.ftclib.command.CommandOpMode;
import com.arcrobotics.ftclib.command.InstantCommand;
import com.arcrobotics.ftclib.command.ParallelCommandGroup;
import com.arcrobotics.ftclib.command.SequentialCommandGroup;
import com.arcrobotics.ftclib.command.WaitCommand;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.Commands.Arm.ArmCommand;
import org.firstinspires.ftc.teamcode.Commands.Drivetrain.DriveToPoseCommand;
import org.firstinspires.ftc.teamcode.Commands.Grabber.GrabberPositionCommand;
import org.firstinspires.ftc.teamcode.Utils.DrivetrainConstants;
import org.firstinspires.ftc.teamcode.Subsystems.Localizer;
import org.firstinspires.ftc.teamcode.Subsystems.ArmSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.Subsystems.GrabberSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.Odometry;
import org.firstinspires.ftc.teamcode.Subsystems.Vision;

@Autonomous
public class AutoBot extends CommandOpMode {

    private Drivetrain drivetrain;
    private ArmSubsystem arm;
    private GrabberSubsystem grabber;
    private IntakeSubsystem intake;
    private Odometry odometry;
    private DrivetrainConstants constants = new DrivetrainConstants();
    private Localizer localizer;
    private Vision vision;

    @Override
    public void waitForStart() {
        super.waitForStart();
        intake.setGrabberPosition(0.1,1,0.5,0.5);
        //
        // odometry.setPoseXYH(0.6,0,0);


    }

    @Override
    public void initialize() {
        // 3 Piece
        telemetry = new MultipleTelemetry(FtcDashboard.getInstance().getTelemetry(), telemetry);


        drivetrain = new Drivetrain(hardwareMap, telemetry, constants);
        arm = new ArmSubsystem(hardwareMap, telemetry);
        odometry = new Odometry(hardwareMap, telemetry);
        vision = new Vision(hardwareMap, telemetry);
        grabber = new GrabberSubsystem(hardwareMap);
        intake = new IntakeSubsystem(hardwareMap, telemetry);

        localizer = new Localizer(vision, odometry);


        schedule(
                new SequentialCommandGroup(
                // START
                new InstantCommand(()->{grabber.closeClaw();}),
                // GO TO HIGH-BAR
                new ParallelCommandGroup(
                        new DriveToPoseCommand(drivetrain, odometry,-0.03,0.78,0),
                        new GrabberPositionCommand(grabber, GrabberPositionCommand.Positions.HIGH_BAR)
                ),
                new WaitCommand(250),
                // PLACE ON HIGH-BAR
                new ArmCommand(arm, 870),
                new WaitCommand(100),
                new InstantCommand(()->{grabber.openClaw();}),
                new ArmCommand(arm, 0),
                // GO TO AND DRAG YELLOW SAMPLE
                new DriveToPoseCommand(drivetrain, odometry,0,0.60,0),
                new DriveToPoseCommand(drivetrain, odometry,0.92,0.67,0),
                new DriveToPoseCommand(drivetrain, odometry,0.92,1.22,0),
                new DriveToPoseCommand(drivetrain, odometry,1.22,1.22,0),
                new DriveToPoseCommand(drivetrain, odometry,1.22,0.21,0),
                new DriveToPoseCommand(drivetrain, odometry,1.22,0.65,0),
                // GO AND GRAB HUMAN PLAYER SPECIMEN FIRST
                new ParallelCommandGroup(
                        new DriveToPoseCommand(drivetrain, odometry,0.9,-0.01,0),
                        new GrabberPositionCommand(grabber, GrabberPositionCommand.Positions.PREBASKET)
                ),
                new WaitCommand(500),
                new InstantCommand(()-> {grabber.closeClaw();}),
                new WaitCommand(500),
                // GO TO HIGH-BAR SECOND
                new ParallelCommandGroup(
                        new DriveToPoseCommand(drivetrain, odometry,0.05,0.78,0),
                        new ArmCommand(arm, 0),
                        new GrabberPositionCommand(grabber, GrabberPositionCommand.Positions.HIGH_BAR)

                ),
                new WaitCommand(250),
                // PLACE 2ND SPECIMEN TO HIGH BAR
                new ArmCommand(arm, 870).withTimeout(2000),
                new InstantCommand(()->{grabber.openClaw();}),
                new WaitCommand(100),
                new ArmCommand(arm, 0),
                // GO TO HUMAN FOR 3RD SPECIMEN
                new ParallelCommandGroup(
                        new DriveToPoseCommand(drivetrain, odometry,0.9,0,0),
                        new GrabberPositionCommand(grabber, GrabberPositionCommand.Positions.PREBASKET)
                ),
                new WaitCommand(500),
                new InstantCommand(()-> {grabber.closeClaw();}),
                new WaitCommand(500),
                // GO TO HIGH BAR 3RD SPECIMEN
                new ParallelCommandGroup(
                        new DriveToPoseCommand(drivetrain, odometry,0.09,0.78,0),
                        new ArmCommand(arm, 0),
                        new GrabberPositionCommand(grabber, GrabberPositionCommand.Positions.HIGH_BAR)

                ),
                new WaitCommand(250),
                new ArmCommand(arm, 870),
                new WaitCommand(1000),
                new InstantCommand(()->{grabber.openClaw();}),
                new WaitCommand(100),
                // GO TO OBSERVATION ZONE FOR PARK
                new ParallelCommandGroup(
                        new ArmCommand(arm, 0),
                        new DriveToPoseCommand(drivetrain, odometry,0.9,0,0)
                )


        ));

    }

}



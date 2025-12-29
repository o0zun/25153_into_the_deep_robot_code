package org.firstinspires.ftc.teamcode.Op_Modes.Auto;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.arcrobotics.ftclib.command.CommandOpMode;
import com.arcrobotics.ftclib.command.InstantCommand;
import com.arcrobotics.ftclib.command.ParallelCommandGroup;
import com.arcrobotics.ftclib.command.SequentialCommandGroup;
import com.arcrobotics.ftclib.command.WaitCommand;
import com.qualcomm.hardware.sparkfun.SparkFunOTOS;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.Commands.Arm.ArmCommand;
import org.firstinspires.ftc.teamcode.Commands.AutoCommands.GrabGoPlaceCommand;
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
public class AutoFourBot extends CommandOpMode {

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
        intake.setGrabberPosition(0.25,0.8,0.1,0.5);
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
                        new ArmCommand(arm, 885),
                        new WaitCommand(100),
                        new InstantCommand(()->{grabber.openClaw();}),
                        new ArmCommand(arm, 0),
                        // GO TO AND DRAG YELLOW SAMPLE
                        new DriveToPoseCommand(drivetrain, odometry,0,0.55,0),
                        new DriveToPoseCommand(drivetrain, odometry,0.92,0.67,0),
                        new DriveToPoseCommand(drivetrain, odometry,0.92,1.22,0),
                        new DriveToPoseCommand(drivetrain, odometry,1.22,1.22,0),
                        new DriveToPoseCommand(drivetrain, odometry,1.22,0.21,0),
                        new DriveToPoseCommand(drivetrain, odometry,1.22,1.22,0),
                        new DriveToPoseCommand(drivetrain, odometry,1.45,1.22,0),
                        new DriveToPoseCommand(drivetrain, odometry,1.45,0.21,0),
                        new DriveToPoseCommand(drivetrain, odometry,1.45,0.65,0),
                        // GO AND GRAB HUMAN PLAYER SPECIMEN FIRST
                        new GrabGoPlaceCommand(drivetrain, grabber, arm, odometry, new SparkFunOTOS.Pose2D(0.92, 0, 0), new SparkFunOTOS.Pose2D(0.05, 0.78, 0)),
                        new GrabGoPlaceCommand(drivetrain, grabber, arm, odometry, new SparkFunOTOS.Pose2D(0.9, 0, 0), new SparkFunOTOS.Pose2D(0.11, 0.78, 0)),
                        new GrabGoPlaceCommand(drivetrain, grabber, arm, odometry, new SparkFunOTOS.Pose2D(0.9, 0, 0), new SparkFunOTOS.Pose2D(0.16, 0.78, 0)),


                        // GO TO HUMAN FOR 3RD SPECIMEN

                        //dddfghjklşişlkjhgtf
                        new GrabberPositionCommand(grabber, GrabberPositionCommand.Positions.PICK),
                        new DriveToPoseCommand(drivetrain, odometry, 0.9,0,0)

                        // GO TO OBSERVATION ZONE FOR PARK



                ));

    }

}





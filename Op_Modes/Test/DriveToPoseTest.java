package org.firstinspires.ftc.teamcode.Op_Modes.Test;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.arcrobotics.ftclib.command.CommandOpMode;
import com.arcrobotics.ftclib.command.SequentialCommandGroup;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.qualcomm.hardware.sparkfun.SparkFunOTOS;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Commands.AutoCommands.GrabGoPlaceCommand;
import org.firstinspires.ftc.teamcode.Commands.Drivetrain.DefaultDriveCommand;
import org.firstinspires.ftc.teamcode.Commands.Drivetrain.DriveToPoseCommand;
import org.firstinspires.ftc.teamcode.Utils.DrivetrainConstants;
import org.firstinspires.ftc.teamcode.Subsystems.ArmSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.Subsystems.GrabberSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.Odometry;

@Config
@TeleOp
public class DriveToPoseTest extends CommandOpMode {

    private Drivetrain drivetrain;
    private ArmSubsystem arm;
    private GrabberSubsystem grabber;
    private IntakeSubsystem intake;
    private Odometry odometry;
    private DrivetrainConstants constants = new DrivetrainConstants();
    private GamepadEx gamepadEx;
    private GamepadEx gamepadCo;
    private DefaultDriveCommand defaultDriveCommand;
    public static double x = 0, y = 0, h = 0;



    @Override
    public void waitForStart() {
        super.waitForStart();
        grabber.closeClaw();
        odometry.configureOdometry();


    }


    @Override
    public void initialize() {


        telemetry = new MultipleTelemetry(FtcDashboard.getInstance().getTelemetry(), telemetry);
        drivetrain = new Drivetrain(hardwareMap, telemetry, constants);
        odometry = new Odometry(hardwareMap, telemetry);
        grabber = new GrabberSubsystem(hardwareMap);
        intake = new IntakeSubsystem(hardwareMap, telemetry);
        arm = new ArmSubsystem(hardwareMap, telemetry);
        DriveToPoseCommand command = new DriveToPoseCommand(drivetrain, odometry, x, y, h);

        defaultDriveCommand =
                new DefaultDriveCommand(
                        drivetrain,
                        () -> gamepadEx.getLeftX(),
                        () -> gamepadEx.getLeftY(),
                        () -> gamepadEx.getRightX()
                );



        gamepadEx = new GamepadEx(gamepad1);
        gamepadCo = new GamepadEx(gamepad2);

        drivetrain.setDefaultCommand(defaultDriveCommand);


        gamepadEx.getGamepadButton(GamepadKeys.Button.DPAD_LEFT)
                .whenPressed(new DriveToPoseCommand(drivetrain, odometry,-1,0,0));
        gamepadEx.getGamepadButton(GamepadKeys.Button.DPAD_RIGHT)
                .whenPressed(new DriveToPoseCommand(drivetrain, odometry,1,0,0));
        gamepadEx.getGamepadButton(GamepadKeys.Button.DPAD_UP)
                .whenPressed(new DriveToPoseCommand(drivetrain, odometry,0,1,0));
        gamepadEx.getGamepadButton(GamepadKeys.Button.DPAD_DOWN)
                .whenPressed(new DriveToPoseCommand(drivetrain, odometry,0,-1,0));
        gamepadEx.getGamepadButton(GamepadKeys.Button.A)
                .whenPressed(command);
        gamepadEx.getGamepadButton(GamepadKeys.Button.B)
                .whenPressed(new SequentialCommandGroup(
                        new DriveToPoseCommand(drivetrain,odometry, 2.4,0,0),
                        new DriveToPoseCommand(drivetrain,odometry, 2.4,2.4,0),
                        new DriveToPoseCommand(drivetrain,odometry, 0,2.4,0),
                        new DriveToPoseCommand(drivetrain,odometry, 0,0,0)
                        ));
        gamepadEx.getGamepadButton(GamepadKeys.Button.X)
                        .whenPressed(new GrabGoPlaceCommand(drivetrain, grabber, arm, odometry ,new SparkFunOTOS.Pose2D(0.9,0,0), new SparkFunOTOS.Pose2D(0.09, 0.78, 0)));

        gamepadEx.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER).whenPressed(odometry::reset);

        register(drivetrain, arm, odometry);
        schedule(defaultDriveCommand);







    }
}

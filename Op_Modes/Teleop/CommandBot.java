package org.firstinspires.ftc.teamcode.Op_Modes.Teleop;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.arcrobotics.ftclib.command.CommandOpMode;
import com.arcrobotics.ftclib.command.InstantCommand;
import com.arcrobotics.ftclib.command.SequentialCommandGroup;
import com.arcrobotics.ftclib.command.WaitCommand;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Commands.Arm.ArmCommand;
import org.firstinspires.ftc.teamcode.Commands.Drivetrain.DefaultDriveCommand;
import org.firstinspires.ftc.teamcode.Commands.Grabber.GrabberPositionCommand;
import org.firstinspires.ftc.teamcode.Commands.Intake.IntakeGrabberCommand;
import org.firstinspires.ftc.teamcode.Commands.Intake.IntakeSliderCommand;
import org.firstinspires.ftc.teamcode.Commands.TeleopCommands.IntakeAutoDrop;
import org.firstinspires.ftc.teamcode.Commands.TeleopCommands.IntakeAutoPickCommand;
import org.firstinspires.ftc.teamcode.Commands.TeleopCommands.SliderJoystickCommand;
import org.firstinspires.ftc.teamcode.Commands.TeleopCommands.IntakeAutoPrepickCommand;
import org.firstinspires.ftc.teamcode.Commands.TeleopCommands.TransferCommand;
import org.firstinspires.ftc.teamcode.Commands.TeleopCommands.TransferDropCommand;
import org.firstinspires.ftc.teamcode.Utils.DrivetrainConstants;
import org.firstinspires.ftc.teamcode.Subsystems.Localizer;
import org.firstinspires.ftc.teamcode.Subsystems.ArmSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.Subsystems.GrabberSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.Subsystems.Odometry;
import org.firstinspires.ftc.teamcode.Subsystems.Vision;
import org.firstinspires.ftc.teamcode.Commands.TeleopCommands.GrabberAutoPickCommand;
import org.firstinspires.ftc.teamcode.Commands.TeleopCommands.GrabberAutoPlaceCommand;

@Config
@TeleOp
public class CommandBot extends CommandOpMode {

    private Drivetrain drivetrain;
    private ArmSubsystem arm;
    private GrabberSubsystem grabber;
    private IntakeSubsystem intake;
    private Odometry odometry;
    private DrivetrainConstants constants = new DrivetrainConstants();
    private GamepadEx gamepadEx;
    private GamepadEx gamepadCo;
    private DefaultDriveCommand defaultDriveCommand;
    private SliderJoystickCommand intakeAutoPickCommand;
    private Localizer localizer;
    private Vision vision;



    @Override
    public void waitForStart() {
        super.waitForStart();
        grabber.closeClaw();
        schedule(new GrabberPositionCommand(grabber, GrabberPositionCommand.Positions.PICK));
        schedule(new IntakeGrabberCommand(intake, IntakeGrabberCommand.Positions.START));
        odometry.configureOdometry();

    }


    @Override
    public void initialize() {


        telemetry = new MultipleTelemetry(FtcDashboard.getInstance().getTelemetry(), telemetry);


        drivetrain = new Drivetrain(hardwareMap, telemetry, constants);
        arm = new ArmSubsystem(hardwareMap, telemetry);
        odometry = new Odometry(hardwareMap, telemetry);
        vision = new Vision(hardwareMap, telemetry);
        grabber = new GrabberSubsystem(hardwareMap);
        intake = new IntakeSubsystem(hardwareMap, telemetry);

        localizer = new Localizer(vision, odometry);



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




        //TELEOP COMMANDS 1

        gamepadEx.getGamepadButton(GamepadKeys.Button.A).whenPressed(new GrabberAutoPickCommand(grabber,arm), false)
                .whenReleased(new ArmCommand(arm,0));

        gamepadEx.getGamepadButton(GamepadKeys.Button.B).whenPressed(new GrabberPositionCommand(grabber, GrabberPositionCommand.Positions.PICK));

        gamepadEx.getGamepadButton(GamepadKeys.Button.Y)
                .whenPressed(new GrabberAutoPlaceCommand(grabber,arm))
                .whenReleased(new SequentialCommandGroup(
                        new ArmCommand(arm, 885),
                        new WaitCommand(300),
                        new InstantCommand(grabber::openClaw),
                        new ArmCommand(arm, 0),
                        new GrabberPositionCommand(grabber, GrabberPositionCommand.Positions.PICK)
                ));

        gamepadEx.getGamepadButton(GamepadKeys.Button.X).whenPressed(new GrabberPositionCommand(grabber, GrabberPositionCommand.Positions.TRANSFER));
        gamepadEx.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER).whenPressed(odometry::reset);

        gamepadEx.getGamepadButton(GamepadKeys.Button.LEFT_STICK_BUTTON)
                .whenPressed(new InstantCommand(()->{
                    DrivetrainConstants.Max_Auto_Speed_X = 0.7;
                    DrivetrainConstants.Max_Auto_Speed_Y = 0.7;
                    DrivetrainConstants.Max_Auto_Speed_Yaw = 0.7;
                }))
                .whenReleased(new InstantCommand(()->{
                    DrivetrainConstants.Max_Auto_Speed_X = 0.5;
                    DrivetrainConstants.Max_Auto_Speed_Y = 0.3;
                    DrivetrainConstants.Max_Auto_Speed_Yaw = 0.35;
                }));

        gamepadEx.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER).whenPressed(drivetrain::resetHeading);


        //TELEOP COMMANDS 2

        gamepadCo.getGamepadButton(GamepadKeys.Button.A).whenPressed(new IntakeAutoPrepickCommand(intake));

        gamepadCo.getGamepadButton(GamepadKeys.Button.B).whenPressed(new IntakeAutoPickCommand(intake)).whenReleased(new SequentialCommandGroup(
                new InstantCommand(()->{intake.setClaw(0.5);}),
                new IntakeGrabberCommand(intake, IntakeGrabberCommand.Positions.START),
                new IntakeSliderCommand(intake, 0)
        ));

        gamepadCo.getGamepadButton(GamepadKeys.Button.Y).whenPressed(new SequentialCommandGroup(
                        new IntakeSliderCommand(intake, 800),
                        new WaitCommand(150),
                        new IntakeGrabberCommand(intake, IntakeGrabberCommand.Positions.DROP)
                ))
                        .whenReleased(new SequentialCommandGroup(
                                new IntakeGrabberCommand(intake, IntakeGrabberCommand.Positions.START),
                                new WaitCommand(300),
                                new IntakeSliderCommand(intake, 0)
                        ));

        gamepadCo.getGamepadButton(GamepadKeys.Button.DPAD_UP)
                .whenPressed(new ArmCommand(arm, 2850))
                .whenReleased(new ArmCommand(arm, 1500));

        gamepadCo.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER).whenPressed(new TransferCommand(intake, grabber, arm))
                .whenReleased(new TransferDropCommand(grabber, arm));
        /*gamepadCo.getGamepadButton(GamepadKeys.Button.X)
                        .whenPressed(new InstantCommand(()->{
                            arm.setArmPower(-0.8);
                        }))
                        .whenReleased(new InstantCommand(()->{
                            arm.setArmPower(0);
                        }));

         */

        intake.setDefaultCommand(new SliderJoystickCommand(intake,()->gamepadCo.getLeftY()));

















/**
        gamepadCo.getGamepadButton(GamepadKeys.Button.A).whenPressed(new IntakeAutoPrepickCommand(intake))
                .whenReleased(new IntakeAutoPickCommand(intake));

        gamepadCo.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER).whenPressed(new IntakeAutoPrepickCommand(intake))
                .whenReleased(new IntakeAutoPickVertical(intake));

        gamepadCo.getGamepadButton(GamepadKeys.Button.B).whenPressed(new IntakeAutoDrop(intake))
                        .whenReleased(new SequentialCommandGroup(
                                new IntakeGrabberCommand(intake, IntakeGrabberCommand.Positions.START),
                                new WaitCommand(500),
                                new IntakeSliderCommand(intake, 0)
                        ));

        gamepadCo.getGamepadButton(GamepadKeys.Button.DPAD_UP).whenPressed(new IntakeSliderCommand(intake, 1500));
        //gamepadCo.getGamepadButton(GamepadKeys.Button.DPAD_DOWN).whenPressed(new IntakeSliderCommand(intake, 0));

        gamepadCo.getGamepadButton(GamepadKeys.Button.DPAD_DOWN)
                .whenPressed(new TransferCommand(intake, grabber, arm))
                .whenReleased(new TransferDropCommand(grabber, arm));

        register(drivetrain, arm, odometry, intake);
        schedule(defaultDriveCommand);**/


    }
}

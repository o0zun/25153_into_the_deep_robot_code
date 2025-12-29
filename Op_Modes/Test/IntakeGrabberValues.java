package org.firstinspires.ftc.teamcode.Op_Modes.Test;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.arcrobotics.ftclib.command.CommandOpMode;
import com.arcrobotics.ftclib.command.CommandScheduler;
import com.arcrobotics.ftclib.command.InstantCommand;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Commands.Intake.IntakeGrabberCommand;
import org.firstinspires.ftc.teamcode.Subsystems.IntakeSubsystem;

@Config
@TeleOp
public class IntakeGrabberValues extends CommandOpMode {

    private IntakeSubsystem intakeSubsystem;
    private GamepadEx gamepadEx;
    public static double extensionRotatorPos = 0, hookRotatorPos = 0, clawRotatorPos = 0, clawPos = 0;

    @Override
    public void initialize() {
        intakeSubsystem = new IntakeSubsystem(hardwareMap, telemetry);
        gamepadEx = new GamepadEx(gamepad1);
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
        intakeSubsystem = new IntakeSubsystem(hardwareMap, telemetry);

        CommandScheduler.getInstance().run();

        gamepadEx.getGamepadButton(GamepadKeys.Button.DPAD_LEFT).whenPressed(new InstantCommand(()->{
            intakeSubsystem.setClawRotator(clawRotatorPos);
        }));
        gamepadEx.getGamepadButton(GamepadKeys.Button.DPAD_DOWN).whenPressed(new InstantCommand(()->{
            intakeSubsystem.setHookRotator(hookRotatorPos);
        }));
        gamepadEx.getGamepadButton(GamepadKeys.Button.DPAD_UP).whenPressed(new InstantCommand(()->{
            intakeSubsystem.setExtensionRotator(clawRotatorPos);
        }));
        gamepadEx.getGamepadButton(GamepadKeys.Button.DPAD_RIGHT).whenPressed(new InstantCommand(()->{
            intakeSubsystem.setGrabberPosition(extensionRotatorPos, hookRotatorPos, clawRotatorPos, clawPos);
        }));
        gamepadEx.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER).whenPressed(new InstantCommand(()->{
            intakeSubsystem.openClaw();
        }));
        gamepadEx.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER).whenPressed(new InstantCommand(()->{
            intakeSubsystem.closeClaw();
        }));


        gamepadEx.getGamepadButton(GamepadKeys.Button.X).whenPressed(new IntakeGrabberCommand(intakeSubsystem,
                IntakeGrabberCommand.Positions.PICK));

        gamepadEx.getGamepadButton(GamepadKeys.Button.A).whenPressed(new IntakeGrabberCommand(intakeSubsystem,
                IntakeGrabberCommand.Positions.DROP));

        gamepadEx.getGamepadButton(GamepadKeys.Button.B).whenPressed(new IntakeGrabberCommand(intakeSubsystem,
                IntakeGrabberCommand.Positions.START));

        gamepadEx.getGamepadButton(GamepadKeys.Button.Y)
                .whenPressed(
                        new IntakeGrabberCommand(intakeSubsystem, IntakeGrabberCommand.Positions.TRANSFER));


        register(intakeSubsystem);

    }
}

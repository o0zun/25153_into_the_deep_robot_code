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

import org.firstinspires.ftc.teamcode.Commands.Grabber.GrabberPositionCommand;
import org.firstinspires.ftc.teamcode.Subsystems.GrabberSubsystem;

@Config
@TeleOp
public class GrabberValues extends CommandOpMode {

    private GrabberSubsystem grabberSubsystem;
    private GamepadEx gamepadEx;
    public static double grabberRotatorPos = 0, hookRotatorPos = 0, clawRotatorPos = 0;
    public static GrabberPositionCommand.Positions positions = GrabberPositionCommand.Positions.HIGH_BAR;

    @Override
    public void initialize() {
        grabberSubsystem = new GrabberSubsystem(hardwareMap);
        gamepadEx = new GamepadEx(gamepad1);
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());

        CommandScheduler.getInstance().run();

        gamepadEx.getGamepadButton(GamepadKeys.Button.DPAD_LEFT).whenPressed(new InstantCommand(()->{
            grabberSubsystem.setClawRotator(clawRotatorPos);
        }));
        gamepadEx.getGamepadButton(GamepadKeys.Button.DPAD_DOWN).whenPressed(new InstantCommand(()->{
            grabberSubsystem.setHookRotator(hookRotatorPos);
        }));
        gamepadEx.getGamepadButton(GamepadKeys.Button.DPAD_UP).whenPressed(new InstantCommand(()->{
            grabberSubsystem.setGrabberRotator(grabberRotatorPos);
        }));
        gamepadEx.getGamepadButton(GamepadKeys.Button.DPAD_RIGHT).whenPressed(new InstantCommand(()->{
            grabberSubsystem.setGrabberPosition(grabberRotatorPos, hookRotatorPos, clawRotatorPos);
        }));
        gamepadEx.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER).whenPressed(new InstantCommand(()->{
            grabberSubsystem.openClaw();
        }));
        gamepadEx.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER).whenPressed(new InstantCommand(()->{
            grabberSubsystem.closeClaw();
        }));


        register(grabberSubsystem);

    }

}

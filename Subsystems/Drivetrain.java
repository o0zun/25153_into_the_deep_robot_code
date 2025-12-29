package org.firstinspires.ftc.teamcode.Subsystems;


import androidx.core.math.MathUtils;

import com.arcrobotics.ftclib.command.SubsystemBase;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Utils.DrivetrainConstants;

public class Drivetrain extends SubsystemBase {

    public Telemetry telemetry;

    private DcMotor frontLeftMotor;
    private DcMotor backLeftMotor;
    private DcMotor frontRightMotor;
    private DcMotor backRightMotor;

    private IMU.Parameters parameters;
    private IMU imu;

    private DrivetrainConstants constants = new DrivetrainConstants();

    public Drivetrain(HardwareMap hardwareMap, Telemetry telemetry, DrivetrainConstants constants){

        this.constants = constants;

        frontLeftMotor = hardwareMap.get(DcMotor.class, constants.frontLeftMotorName);
        backLeftMotor = hardwareMap.get(DcMotor.class, constants.backLeftMotorName);
        frontRightMotor = hardwareMap.get(DcMotor.class, constants.frontRightMotorName);
        backRightMotor = hardwareMap.get(DcMotor.class, constants.backRightMotorName);

        imu = hardwareMap.get(IMU.class, "imu");
        imuParameters();
        imu.initialize(parameters);

        this.telemetry = telemetry;

        setMotorDirections(
                constants.frontLeftMotorDirection,
                constants.backLeftMotorDirection,
                constants.frontRightMotorDirection,
                constants.backRightMotorDirection
                );
        setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);


    }

    @Override
    public void periodic() {
        telemetry.addData("Imu Heading", imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES));
        telemetry.update();
    }

    public void imuParameters(){
        parameters = new IMU.Parameters(new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.UP,
                RevHubOrientationOnRobot.UsbFacingDirection.FORWARD));
    }

    public void setMotorDirections(DcMotorSimple.Direction frontLeftMotorDirection,
                                   DcMotorSimple.Direction backLeftMotorDirection,
                                   DcMotorSimple.Direction frontRightMotorDirection,
                                   DcMotorSimple.Direction backRightMotorDirection){

        frontLeftMotor.setDirection(frontLeftMotorDirection);
        backLeftMotor.setDirection(backLeftMotorDirection);

        frontRightMotor.setDirection(frontRightMotorDirection);
        backRightMotor.setDirection(backRightMotorDirection);
    }

    public double getBotHeading(){
        return imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS);
    }

    public void resetHeading(){
        imu.initialize(parameters);
        imu.resetYaw();
    }

    public void setMotorsPower(double frontLeftPower,
                               double backLeftPower,
                               double frontRightPower,
                               double backRightPower){
        frontLeftMotor.setPower(frontLeftPower);
        backLeftMotor.setPower(backLeftPower);
        frontRightMotor.setPower(frontRightPower);
        backRightMotor.setPower(backRightPower);

    }
    public void setZeroPowerBehavior(DcMotor.ZeroPowerBehavior zeroPowerBehavior){
        frontLeftMotor.setZeroPowerBehavior(zeroPowerBehavior);
        backLeftMotor.setZeroPowerBehavior(zeroPowerBehavior);
        frontRightMotor.setZeroPowerBehavior(zeroPowerBehavior);
        backRightMotor.setZeroPowerBehavior(zeroPowerBehavior);
    }

    public void moveRobot(double x,double y,double rx, double botHeading){
        // Rotate the movement direction counter to the bot's rotation
        double rotX = x * Math.cos(-botHeading) - y * Math.sin(-botHeading);
        double rotY = x * Math.sin(-botHeading) + y * Math.cos(-botHeading);

        rotX = rotX * 1.1;  // Counteract imperfect strafing

        rotY = MathUtils.clamp(rotY, -constants.Max_Auto_Speed_Y, constants.Max_Auto_Speed_Y);
        rotX = MathUtils.clamp(rotX, -constants.Max_Auto_Speed_X, constants.Max_Auto_Speed_X);

        rx = MathUtils.clamp(rx, -constants.Max_Auto_Speed_Yaw, constants.Max_Auto_Speed_Yaw);

        // Denominator is the largest motor power (absolute value) or 1
        // This ensures all the powers maintain the same ratio,
        // but only if at least one is out of the range [-1, 1]
        double denominator = Math.max(Math.abs(rotY) + Math.abs(rotX) + Math.abs(rx), 1);
        double frontLeftPower = (rotY + rotX + rx) / denominator;
        double backLeftPower = (rotY - rotX + rx) / denominator;
        double frontRightPower = (rotY - rotX - rx) / denominator;
        double backRightPower = (rotY + rotX - rx) / denominator;


        setMotorsPower(frontLeftPower,backLeftPower,frontRightPower,backRightPower);
    }

    public void moveRobotRobotCentric(double x, double y, double yaw) {

        y = Range.clip(y, -constants.Max_Auto_Speed_Y, constants.Max_Auto_Speed_Y);
        x = Range.clip(x, -constants.Max_Auto_Speed_X, constants.Max_Auto_Speed_X);
        yaw = Range.clip(yaw, -constants.Max_Auto_Speed_Yaw, constants.Max_Auto_Speed_Yaw);
        // Calculate wheel powers.
        double leftFrontPower    =  y +x -yaw;
        double rightFrontPower   =  y -x +yaw;
        double leftBackPower     =  y -x -yaw;
        double rightBackPower    =  y +x +yaw;

        // Normalize wheel powers to be less than 1.0
        double max = Math.max(Math.abs(leftFrontPower), Math.abs(rightFrontPower));
        max = Math.max(max, Math.abs(leftBackPower));
        max = Math.max(max, Math.abs(rightBackPower));

        if (max > 1.0) {
            leftFrontPower /= max;
            rightFrontPower /= max;
            leftBackPower /= max;
            rightBackPower /= max;
        }

        // Send powers to the wheels.
        frontLeftMotor.setPower(leftFrontPower);
        frontRightMotor.setPower(rightFrontPower);
        backLeftMotor.setPower(leftBackPower);
        backRightMotor.setPower(rightBackPower);
    }

}

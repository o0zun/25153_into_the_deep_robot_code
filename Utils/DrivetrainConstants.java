package org.firstinspires.ftc.teamcode.Utils;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@Config
public final class DrivetrainConstants {

    public static double Max_Auto_Speed_X = 0.6;
    public static double Max_Auto_Speed_Y = 0.5;
    public static double Max_Auto_Speed_Yaw = 0.35;

    public final DcMotorSimple.Direction frontLeftMotorDirection = DcMotorSimple.Direction.REVERSE;
    public final DcMotorSimple.Direction backLeftMotorDirection = DcMotorSimple.Direction.FORWARD;
    public final DcMotorSimple.Direction frontRightMotorDirection = DcMotorSimple.Direction.FORWARD;
    public final DcMotorSimple.Direction backRightMotorDirection = DcMotorSimple.Direction.FORWARD;

    public final String frontLeftMotorName = "left_front_drive";
    public final String backLeftMotorName = "left_back_drive";
    public final String frontRightMotorName = "right_front_drive";
    public final String backRightMotorName = "right_back_drive";


}

package org.firstinspires.ftc.teamcode.Subsystems;

import com.arcrobotics.ftclib.geometry.Pose2d;
import com.arcrobotics.ftclib.geometry.Rotation2d;
import com.arcrobotics.ftclib.geometry.Translation2d;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Subsystems.Odometry;
import org.firstinspires.ftc.teamcode.Subsystems.Vision;

public class Localizer {

    private Odometry odometry;
    private Vision vision;

    public Localizer(Vision vision, Odometry odometry){
        this.vision = vision;
        this.odometry = odometry;
    }

    public Pose2d getPoseOdometry(){
        Pose2d robotPose = new Pose2d(odometry.getPose().x, odometry.getPose().y, new Rotation2d(odometry.getPose().h));
        return robotPose;
    }

    public Pose2d getPoseVision(){
        Pose2d robotPose = new Pose2d(vision.xPose, vision.yPose, new Rotation2d(vision.yaw));
        return robotPose;
    }
}

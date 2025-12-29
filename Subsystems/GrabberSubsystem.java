package org.firstinspires.ftc.teamcode.Subsystems;

import com.arcrobotics.ftclib.command.SubsystemBase;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class GrabberSubsystem extends SubsystemBase {


    //TODO İSİMLER İYİ(auuuuuu) Mİ?
    private Servo grabberRotator;
    private Servo hookRotator;
    private Servo clawRotator;
    public GrabberSubsystem(HardwareMap hardwareMap){
        grabberRotator = hardwareMap.get(Servo.class, "grabberRotator");
        hookRotator = hardwareMap.get(Servo.class, "hookRotator");
        clawRotator = hardwareMap.get(Servo.class, "clawRotator");

        hookRotator.setDirection(Servo.Direction.FORWARD);
    }

    public void setGrabberPosition(double grabberRotator, double hookRotator, double clawRotator){
        setGrabberRotator(grabberRotator);
        setHookRotator(hookRotator);
        setClawRotator(clawRotator);
    }
    public void openClaw(){
        clawRotator.setPosition(0.55);
    }
    public void closeClaw(){
        clawRotator.setPosition(1);
    }
    public void setGrabberRotator(double position){
        grabberRotator.setPosition(position);
    }
    public void setHookRotator(double position){
        hookRotator.setPosition(position);
    }
    public void setClawRotator(double position){
        clawRotator.setPosition(position);
    }
}

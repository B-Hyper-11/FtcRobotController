package org.firstinspires.ftc.mechanisms;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class FlowerArmsMech {
    private Servo leftArm, rightArm;

    public void init(HardwareMap hwMap){
        leftArm=hwMap.get(Servo.class, "leftArm");
        rightArm=hwMap.get(Servo.class, "rightArm");
    }

    public void setLeftArm(double pos){
        leftArm.setPosition(pos);
    }

    public void setRightArm(double pos){
        rightArm.setPosition(pos);
    }
    public void rotateLeftArm(double rate){
        leftArm.setPosition((leftArm.getPosition()+1 * rate));
    }
    public void rotateRightArm(double rate){
        rightArm.setPosition((rightArm.getPosition()+1 * rate));
    }

    public void resetArms(){
        leftArm.setPosition(0);
        rightArm.setPosition(0);
    }
}

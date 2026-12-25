package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.mechanisms.FlowerArmsMech;

@TeleOp(name="FlowerArmsTest", group="Test")
public class FlowerArmsTest extends OpMode {

    FlowerArmsMech arms = new FlowerArmsMech();

    //makes it so that if a is pressed, arms go up, press again and arms go down
    boolean toggle_state=false;
    boolean has_pressed_y=false;
    /*
    notes for next time
    1. separate raise and reset
    2. add slow raise and slow lower
     */
    @Override
    public void init(){
        arms.init(hardwareMap);
    }

    @Override
    public void loop(){
        //switches toggle state and sets has pressed a to true
        if(gamepad1.y && !has_pressed_y){
            toggle_state=!toggle_state;
            has_pressed_y=true;
        }

        //when has pressed a is false
        if(!gamepad1.y){
            has_pressed_y=false;
        }

        //uses toggle state to switch arm position
        if(toggle_state){
            arms.setLeftArm(0.5);
            arms.setRightArm(0.5);
        }else{
            arms.resetArms();
        }
        //make this one go up
        if (gamepad1.right_bumper){
            arms.setLeftArm(0);
            arms.setRightArm(0);
        }
        //make this one go down
        if(gamepad1.left_bumper){
            arms.setLeftArm(0);
            arms.setRightArm(0);
        }
        //controlled up
        if(gamepad1.right_trigger > 0){
            arms.rotateLeftArm(gamepad1.right_trigger * -20);
            arms.rotateRightArm(gamepad1.right_trigger * 20);
        }
        //controlled down
        if(gamepad1.left_trigger > 0){
            arms.rotateLeftArm(gamepad1.left_trigger * 20);
            arms.rotateRightArm(gamepad1.left_trigger * -20);
        }
    }
    

    }
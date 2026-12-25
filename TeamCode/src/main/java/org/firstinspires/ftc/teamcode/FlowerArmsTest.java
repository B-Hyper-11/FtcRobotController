package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.mechanisms.FlowerArmsMech;

@TeleOp(name="FlowerArmsTest", group="Test")
public class FlowerArmsTest extends OpMode {

    FlowerArmsMech arms = new FlowerArmsMech();

    //makes it so that if a is pressed, arms go up, press again and arms go down
    boolean toggle_state=false;
    boolean has_pressed_a=false;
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
        if(gamepad1.a && !has_pressed_a){
            toggle_state=!toggle_state;
            has_pressed_a=true;
        }

        //when has pressed a is false
        if(!gamepad1.a){
            has_pressed_a=false;
        }

        //uses toggle state to switch arm position
        if(toggle_state){
            arms.setLeftArm(0.5);
            arms.setRightArm(0.5);
        }else{
            arms.resetArms();
        }
    }
    @Override
    public void init(){
        //hold to raise slower
    }
}

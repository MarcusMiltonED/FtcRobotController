package org.firstinspires.ftc.teamcode.Commands;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Subsystems.Shooter;
@TeleOp
public class Shoot extends OpMode {
    @Override
    public void init (){

    }
    @Override
    public void loop (){
        double motorSpeed = gamepad2.right_trigger;
        Shooter.setMotorSpeed(motorSpeed);

    }
}

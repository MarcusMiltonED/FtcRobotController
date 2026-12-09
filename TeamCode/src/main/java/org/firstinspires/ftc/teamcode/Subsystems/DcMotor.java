package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Subsystems.Shooter;

@TeleOp
public class DcMotor extends OpMode {

    Shooter shooter = new Shooter();


    @Override
    public void init(){
        shooter.init(hardwareMap);

    }

    @Override
    public void loop(){
        shooter.setMotorSpeed(0.5);
        telemetry.addData("Motor Revs", shooter.getMotorRevs());
    }

}



package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Subsystems.Drivetrain;

@TeleOp
public class GTA_Drive extends OpMode {

    private Drivetrain drivetrain = new Drivetrain();

    @Override
    public void init() {
        //Hello
        drivetrain.init((hardwareMap));
    }

    @Override
    public void loop() {

        // speed

        double speed = gamepad1.right_trigger - gamepad1.left_trigger;

        // Control

        double leftSpeed = speed - gamepad1.left_stick_x;
        double rightSpeed = speed + gamepad1.left_stick_x;
        drivetrain.setLeftMotor(leftSpeed);
        drivetrain.setRightMotor(rightSpeed);

    }
}

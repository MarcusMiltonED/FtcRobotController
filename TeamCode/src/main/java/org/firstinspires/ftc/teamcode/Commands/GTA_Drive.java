package org.firstinspires.ftc.teamcode.Commands;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.RobotContainer;

@TeleOp
public class GTA_Drive extends OpMode {


    @Override
    public void init() {
        RobotContainer.drivetrain.init((hardwareMap));
    }

    @Override
    public void loop() {

        // speed

        double speed = gamepad1.right_trigger - gamepad1.left_trigger;

        // Control

        double leftSpeed = speed - gamepad1.left_stick_x;
        double rightSpeed = speed + gamepad1.left_stick_x;
        RobotContainer.drivetrain.setLeftMotor(leftSpeed);
        RobotContainer.drivetrain.setRightMotor(rightSpeed);

    }
}

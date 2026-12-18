package org.firstinspires.ftc.teamcode.Commands;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Gamepad;

import org.firstinspires.ftc.teamcode.RobotContainer;

public class GTA_Drive {


    public void init() {}

    public void loop(Gamepad gamepad1, Gamepad gamepad2) {

        // speed

        double speed = gamepad1.right_trigger - gamepad1.left_trigger;

        // Control

        double leftSpeed = speed - gamepad1.left_stick_x;
        double rightSpeed = speed + gamepad1.left_stick_x;
        RobotContainer.drivetrain.setLeftMotor(leftSpeed);
        RobotContainer.drivetrain.setRightMotor(rightSpeed);

    }
}

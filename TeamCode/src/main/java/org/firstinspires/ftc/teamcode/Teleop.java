package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class Teleop extends OpMode {
    @Override
    public void init() {
        //Init subsystems
        RobotContainer.drivetrain.init(hardwareMap);
        RobotContainer.gyroscope.init(hardwareMap);

        //Init commands
        RobotContainer.gtaDrive.init();
        RobotContainer.deadReck.init();
    }

    @Override
    public void loop() {
        //Loop commands
        RobotContainer.gtaDrive.loop(gamepad1, gamepad2);
        RobotContainer.deadReck.loop();

        telemetry.addData("Heading: ", RobotContainer.deadReck.getHeading());
        telemetry.addData("X: ", RobotContainer.deadReck.getX());
        telemetry.addData("Y: ", RobotContainer.deadReck.getY());
    }
}

package org.firstinspires.ftc.teamcode.Commands;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import org.firstinspires.ftc.teamcode.Functions;
import org.firstinspires.ftc.teamcode.RobotContainer;

public class DeadReck {
    private double x;
    private double y;
    private double lastLeftPosition;
    private double lastRightPosition;

    public void init() {
        x = 0;
        y = 0;
        lastLeftPosition = RobotContainer.drivetrain.getLeftPosition();
        lastRightPosition = RobotContainer.drivetrain.getRightPosition();
    }

    public void loop() {
        double heading = RobotContainer.gyroscope.getHeading();

        double leftDeltaDist = RobotContainer.drivetrain.getLeftPosition() - lastLeftPosition;
        double rightDeltaDist = RobotContainer.drivetrain.getRightPosition() - lastRightPosition;
        double deltaDist = (leftDeltaDist - rightDeltaDist) / 2;

        x += deltaDist * Math.sin(Functions.degToRad(heading));
        y += deltaDist * Math.cos(Functions.degToRad(heading));

        lastLeftPosition = RobotContainer.drivetrain.getLeftPosition();
        lastRightPosition = RobotContainer.drivetrain.getRightPosition();
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public double getHeading() { return RobotContainer.gyroscope.getHeading(); }

    public void reset() {
        x = 0;
        y = 0;
        RobotContainer.gyroscope.reset();
    }
}

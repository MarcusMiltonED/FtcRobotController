package org.firstinspires.ftc.teamcode;

import org.firstinspires.ftc.teamcode.Commands.DeadReck;
import org.firstinspires.ftc.teamcode.Subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.Subsystems.Gyroscope;

public class RobotContainer {
    //Subsystems
    public static Drivetrain drivetrain = new Drivetrain();
    public static Gyroscope gyroscope = new Gyroscope();

    //Commands
    public static DeadReck deadReck = new DeadReck();
}

package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Shooter {

    //Shooter motor
    private DcMotor motorShooter;
    private double ticksPerRev; // revolution

    public void init(HardwareMap haMap) {
        // touch sensor code

        // Dc motor
        motorShooter = haMap.get(DcMotor.class, "Shooter motor");
        motorShooter.setMode(DcMotor.RunMode.RUN_USING_ENCODERS);
        ticksPerRev = motorShooter.getMotorType().getTicksPerRev();

    }

    public static void setMotorSpeed(double speed){
        // accepts values from -1.0 = 1.0
        //motorShooter.setPower(speed);
    }

    public double getMotorRevs() {
        return motorShooter.getCurrentPosition() / ticksPerRev;
    }

}

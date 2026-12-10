package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.GyroSensor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Gyroscope {
    private GyroSensor gyro;

    public void init(HardwareMap hwMap) {
        gyro = hwMap.gyroSensor.get("gyro");
    }

    public double getHeading() {
        return gyro.getHeading();
    }
    public void reset() {
        //TODO: Add code for resetting
    }
}

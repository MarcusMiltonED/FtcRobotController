package org.firstinspires.ftc.teamcode.Subsystems;


import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.Constants;
import org.firstinspires.ftc.teamcode.Functions;

public class Drivetrain {
    // test
    // Declaring some motors
    private DcMotor leftMotor;

    private DcMotor rightMotor;
    // Some motor IDs

    public void init(HardwareMap hwMap){
        leftMotor = hwMap.get(DcMotor.class, Constants.Drivetrain.lMotorId);
        leftMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        rightMotor = hwMap.get(DcMotor.class, Constants.Drivetrain.rMotorId);
        rightMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    public void setLeftMotor (double speed){
        speed = Functions.Clamp(speed) * Constants.Drivetrain.leftMotorDirection;
        leftMotor.setPower(speed);
    }
    public void setRightMotor (double speed){
        speed = Functions.Clamp(speed) * Constants.Drivetrain.rightMotordirection;
        rightMotor.setPower(speed);
    }

    //TODO: convert rotations to meters
    public int getLeftPosition(){
        return leftMotor.getCurrentPosition();
    }
    public int getRightPosition(){
        return rightMotor.getCurrentPosition();
    }
}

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
    private final String LMOTORID = Integer.toString(Constants.LMOTORID);
    private final String RMOTORID = Integer.toString(Constants.RMOTORID);

    public void init(HardwareMap hwMap){
        leftMotor = hwMap.get(DcMotor.class, LMOTORID );
        leftMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        rightMotor = hwMap.get(DcMotor.class, RMOTORID );
        rightMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    public void setLeftMotor (double speed){
        speed = Functions.Clamp(speed);
        leftMotor.setPower(speed);
    }
    public void setRightMotor (double speed){
        speed = Functions.Clamp(speed);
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

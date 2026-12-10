package org.firstinspires.ftc.teamcode;

public class Functions {
    public static double Clamp (double input){
        if (input > 1) { return 1; }
        else if (input < -1) { return -1; }
        return input;
    }
    public static double Clamp (double input, double lower, double higher){
        if (input > higher) { return higher; }
        else if (input < lower) { return lower; }
        return input;
    }

    public static double radToDeg(double rad) { return rad*180/Math.PI; }
    public static double degToRad(double deg) { return deg/180*Math.PI; }
}

package org.firstinspires.ftc.teamcode.Shooter;

import com.bylazar.configurables.annotations.Configurable;

@Configurable
public class ShooterConfig {
    public static double kP = 0.00185; //0.0055 0.00512
    public static double kI = 0.001;
    public static double kD = 0.0001;
    public static double kF = 0.000375;
    public static double targetVelocity = 1515; // ticks/seg 2100 2225
    public static double targetVelocityMid = 1380;
    public static double conditional = 1355; //2000 2140


}

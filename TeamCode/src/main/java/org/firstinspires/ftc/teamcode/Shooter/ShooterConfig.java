package org.firstinspires.ftc.teamcode.Shooter;

import com.bylazar.configurables.annotations.Configurable;

@Configurable
public class ShooterConfig {
    public static double kP = 0.00527; //0.0055 0.00512
    public static double kI = 0.001;
    public static double kD = 0.0;
    public static double kF = 0.000375;
    public static double targetVelocity = 1370; // ticks/seg 2100 2225
    public static double conditional = 1350; //2000 2140


}

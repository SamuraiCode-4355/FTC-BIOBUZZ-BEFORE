package org.firstinspires.ftc.teamcode.Shooter;

import com.bylazar.configurables.annotations.Configurable;

@Configurable
public class ShooterConfig {
    public static double kP = 0.00185; //0.0055 0.00512
    public static double kI = 0.0;   // antes 0.001: SolversLib limita la integral a ±1, así que no aportaba nada
    public static double kD = 0.0;   // antes 0.0001: reaccionaba a la caída de cada tiro y al ruido de la lectura
    public static double kF = 0.000375;
    public static double kFVoltage = 12.8; // voltaje de batería con el que se calibró kF (kF se escala con 12.8 / voltaje)
    public static double targetVelocity = 1500; // ticks/seg perímetro. Antes 1515: sin kD sale ~1% más rápido, 1500 = misma velocidad real
    public static double targetVelocityMid = 1290; // ticks/seg mitad. Antes 1380: se pasaba de altura (video 10/12)
    public static double feedMargin = 25; // alimenta cuando velocidad >= setpoint - feedMargin (reemplaza a conditional)
    public static double conditional = 1355; // ya no se usa en ShooterCommand / ShooterAutonomousCommand


}

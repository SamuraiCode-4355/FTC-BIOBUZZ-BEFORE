package org.firstinspires.ftc.teamcode.Shooter;

import com.bylazar.configurables.annotations.Configurable;

@Configurable
public class ShooterConfig {
    public static double kP = 0.00185; //0.0055 0.00512
    public static double kI = 0.0;   // antes 0.001: SolversLib limita la integral a ±1, así que no aportaba nada
    public static double kD = 0.0;   // antes 0.0001: reaccionaba a la caída de cada tiro y al ruido de la lectura
    public static double kF = 0.000375;
    public static double kFVoltage = 12.8; // voltaje de batería con el que se calibró kF (kF se escala con 12.8 / voltaje)
    public static double targetVelocity = 1380;    // ticks/seg pegado al perímetro (RIGHT_TRIGGER): 90% en cancha
    public static double targetVelocityMid = 1320; // ticks/seg mitad (RIGHT_BUMPER): 1200 no llega, 1500 se pasa; calibrar 1280-1360
    public static double autoVelocity = 1350;      // ticks/seg de los autónomos (shooterSubsystem.start()), igual que antes
    public static double feedMargin = 25;    // alimenta cuando velocidad >= setpoint - feedMargin (reemplaza a conditional)
    public static double feedStopDrop = 60;  // pausa el intake si la velocidad cae más de esto bajo el setpoint (deja recuperar entre tiros)
    public static double feedPower = 0.8;    // potencia del intake al disparar, a feedVoltage
    public static double feedVoltage = 12.1; // con más voltaje se baja la potencia: mismo ritmo de pelotas con batería llena o baja
    public static double conditional = 1355; // ya no se usa en ShooterCommand / ShooterAutonomousCommand


}

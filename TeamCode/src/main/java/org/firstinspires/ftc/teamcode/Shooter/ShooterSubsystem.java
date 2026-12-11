package org.firstinspires.ftc.teamcode.Shooter;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.VoltageSensor;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.controller.PIDController;
import com.seattlesolvers.solverslib.controller.PIDFController;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

import org.firstinspires.ftc.teamcode.Intake.IntakeSubsystem;

public class ShooterSubsystem extends SubsystemBase {
    private final MotorEx shooterMotor1; //DOWN
    private final MotorEx shooterMotor2; //UP
    private final PIDFController pidController;
    private final VoltageSensor battery;
    private final ElapsedTime voltageTimer = new ElapsedTime();
    private double voltage = 12.8;
    private boolean feeding = false;
    private double targetVelocity = ShooterConfig.targetVelocity;
    private double manualPower = 0;
    private boolean pidEnabled = true;

    public ShooterSubsystem(HardwareMap hwMap) {
        shooterMotor1 = new MotorEx(hwMap, "ShooterMotorDOWN");
        shooterMotor1.setInverted(false);
        shooterMotor1.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        shooterMotor1.setRunMode(Motor.RunMode.RawPower);

        shooterMotor2 = new MotorEx(hwMap, "ShooterMotorUP");
        shooterMotor2.setInverted(true);
        shooterMotor2.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        shooterMotor2.setRunMode(Motor.RunMode.RawPower);

        battery = hwMap.voltageSensor.iterator().next();

        pidController = new PIDFController(ShooterConfig.kP, ShooterConfig.kI, ShooterConfig.kD, ShooterConfig.kF);
    }

    public void setTargetVelocity(double tps) {
        if (tps != targetVelocity) feeding = false;
        targetVelocity = tps;
        pidController.setSetPoint(tps);
    }

    public void setManualPower(double power) {
        manualPower = power;
    }

    public void disablePID() {
        pidEnabled = false;
    }

    public void enablePID() {
        pidEnabled = true;
        pidController.reset();
    }

    public void start(){
        setTargetVelocity(ShooterConfig.autoVelocity); // solo lo usan los autónomos
//        manualPower = 0.95;
    }
    public void stop(){
        setTargetVelocity(0);
//        manualPower = 0;
    }

    public double getVelocity() { return shooterMotor1.getVelocity(); }
    public double getTargetVelocity() { return targetVelocity; }

    /** true cuando el flywheel ya está a la velocidad del setpoint actual (perímetro o mitad). */
    public boolean readyToFeed() {
        // Histéresis: empieza a alimentar en setpoint - feedMargin y pausa si cae más de feedStopDrop (después de cada tiro),
        // así cada pelota sale con el flywheel recuperado aunque la batería esté llena.
        double v = getVelocity();
        if (targetVelocity <= 0) feeding = false;
        else if (v >= targetVelocity - ShooterConfig.feedMargin) feeding = true;
        else if (v < targetVelocity - ShooterConfig.feedStopDrop) feeding = false;
        return feeding;
    }

    /** Potencia del intake para alimentar el shooter: igual ritmo de pelotas a cualquier voltaje. */
    public double feedPower() {
        return Math.min(1.0, ShooterConfig.feedPower * ShooterConfig.feedVoltage / voltage);
    }
    public boolean atTarget()   { return pidEnabled && pidController.atSetPoint(); }

    @Override
    public void periodic() {
        double power;

        if (!pidEnabled) {
            power = Math.max(-1, Math.min(1, manualPower));
        } else if (targetVelocity == 0) {
            power = 0;
        } else {
            // kF compensado por batería: la misma velocidad con batería llena o baja (se lee cada 250 ms)
            if (voltageTimer.milliseconds() > 250) { voltage = battery.getVoltage(); voltageTimer.reset(); }
            pidController.setPIDF(ShooterConfig.kP, ShooterConfig.kI, ShooterConfig.kD,
                    ShooterConfig.kF * ShooterConfig.kFVoltage / voltage);
            double out = pidController.calculate(getVelocity());
            power = Math.max(-1, Math.min(1, out));
        }

        shooterMotor1.set(power);
        shooterMotor2.set(power);
    }
}
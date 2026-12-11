package org.firstinspires.ftc.teamcode.Intake;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

public class IntakeSubsystem extends SubsystemBase {
    private final MotorEx IntakeMotor;

    public IntakeSubsystem(HardwareMap hardwareMap){
        IntakeMotor = new MotorEx(hardwareMap, "IntakeMotor");
        IntakeMotor.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
    }
    public double getVelocity(){
        return IntakeMotor.getVelocity();
    }

    public void start() {
        IntakeMotor.set(1);
    }
    public void reverse() {
        IntakeMotor.set(-0.75);
    }

    public void setPower(double power) {
        IntakeMotor.set(power);
    }

    public void stop() {
        IntakeMotor.set(0);
    }

}


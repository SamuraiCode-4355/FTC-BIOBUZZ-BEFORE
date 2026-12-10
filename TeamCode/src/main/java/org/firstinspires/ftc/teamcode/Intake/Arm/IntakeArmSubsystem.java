package org.firstinspires.ftc.teamcode.Intake.Arm;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;
import com.seattlesolvers.solverslib.hardware.servos.ServoExGroup;

public class IntakeArmSubsystem extends SubsystemBase {
    private MotorEx ArmMotor;
    public IntakeArmSubsystem(HardwareMap hwMap){
        ArmMotor = new MotorEx(hwMap, "ArmMotor");
        ArmMotor.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
    }

    public void start(){
        ArmMotor.set(-0.6);
    }
    public void reverse(){
        ArmMotor.set(0.6);
    }
    public void stop(){
        ArmMotor.set(0.0);
    }
    public double getVelocity(){
        return ArmMotor.getVelocity();
    }

    public double getPosition(){
        return ArmMotor.getCurrentPosition();
    }

    @Override
    public void periodic() {
        super.periodic();
    }
}
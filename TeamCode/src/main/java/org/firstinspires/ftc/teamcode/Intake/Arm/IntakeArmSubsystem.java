package org.firstinspires.ftc.teamcode.Intake.Arm;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;
import com.seattlesolvers.solverslib.hardware.servos.ServoExGroup;

public class IntakeArmSubsystem extends SubsystemBase {
    private MotorEx ArmMotor;
    public IntakeArmSubsystem(HardwareMap hwMap){
        ArmMotor = new MotorEx(hwMap, "ArmMotor");
    }

    public void start(){
        ArmMotor.set(0.5);
    }
    public void reverse(){
        ArmMotor.set(0.5);
    }
    public void stop(){
        ArmMotor.set(0.0);
    }
    public double getVelocity(){
        return ArmMotor.getVelocity();
    }

    @Override
    public void periodic() {
        super.periodic();
    }
}
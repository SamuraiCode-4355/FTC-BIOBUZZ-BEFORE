package org.firstinspires.ftc.teamcode.Shooter;

import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.CommandBase;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.teamcode.Intake.IntakeSubsystem;

public class ShooterCommand extends CommandBase {
    ShooterSubsystem shooterSubsystem;
    IntakeSubsystem intakeSubsystem;
    ElapsedTime reverseIntake;
    GamepadEx gamepadEx;
    boolean isClose;

    public ShooterCommand(ShooterSubsystem shooterSubsystem, IntakeSubsystem intakeSubsystem, GamepadEx gamepadEx, boolean isClose){
        this.shooterSubsystem = shooterSubsystem;
        this.intakeSubsystem = intakeSubsystem;
        this.gamepadEx = gamepadEx;
        this.isClose = isClose;
        reverseIntake = new ElapsedTime();
        addRequirements(shooterSubsystem, intakeSubsystem);
//        shooterSubsystem.disablePID();
    }

    @Override
    public void initialize() {
        reverseIntake.reset();
        reverseIntake.startTime();
        shooterSubsystem.setTargetVelocity(isClose ? ShooterConfig.targetVelocityMid:ShooterConfig.targetVelocity);


        super.initialize();
    }

    @Override
    public void execute() {
//        if(isClose==false)
//        {
//            ShooterConfig.targetVelocity = 2225;
//            ShooterConfig.conditional = 2140;
//        }
//        if(isClose == true){
//            ShooterConfig.targetVelocity = 2125;
//            ShooterConfig.conditional = 2050;
//        }

        if (shooterSubsystem.readyToFeed()) {
            intakeSubsystem.setPower(shooterSubsystem.feedPower());
        } else {
            intakeSubsystem.stop(); // espera a que el flywheel se recupere
        }

        super.execute();
    }

    @Override
    public boolean isFinished() {
        return false;
    }

    @Override
    public void end(boolean interrupted) {
        shooterSubsystem.stop();
        intakeSubsystem.stop();
    }
}

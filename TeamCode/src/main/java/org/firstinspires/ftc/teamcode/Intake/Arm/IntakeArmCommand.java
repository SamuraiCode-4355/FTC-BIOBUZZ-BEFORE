package org.firstinspires.ftc.teamcode.Intake.Arm;

import com.seattlesolvers.solverslib.command.CommandBase;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.teamcode.Intake.IntakeSubsystem;

public class IntakeArmCommand extends CommandBase {
    private IntakeArmSubsystem armSubsystem;
    GamepadEx gamepadEx;
    boolean wasDown;
    public IntakeArmCommand(IntakeArmSubsystem armSubsystem, GamepadEx gamepadEx){
        this.armSubsystem = armSubsystem;
        this.gamepadEx = gamepadEx;
        addRequirements(armSubsystem);
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void execute() {
        if (gamepadEx.getButton(GamepadKeys.Button.DPAD_LEFT))
        {
            armSubsystem.start();
        }
        else if (gamepadEx.getButton(GamepadKeys.Button.DPAD_RIGHT)){
            armSubsystem.reverse();
        }
        else {
            armSubsystem.stop();
        }
        super.execute();
    }

    @Override
    public void end(boolean interrupted) {
        armSubsystem.stop();
        super.end(interrupted);
    }

    @Override
    public boolean isFinished() {
        return super.isFinished();
    }
}
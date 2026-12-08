package org.firstinspires.ftc.teamcode.Intake.servo;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.seattlesolvers.solverslib.command.CommandBase;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.teamcode.Intake.IntakeSubsystem;

@Disabled
public class IntakeServoCommand extends CommandBase {
    private IntakeServoSubsystem servoSubsystem;
    private IntakeSubsystem intakeSubsystem;
    GamepadEx gamepadEx;
    boolean wasDown;
    public IntakeServoCommand(IntakeServoSubsystem servoSubsystem, IntakeSubsystem intakeSubsystem, GamepadEx gamepadEx){
        this.servoSubsystem = servoSubsystem;
        this.intakeSubsystem = intakeSubsystem;
        this.gamepadEx = gamepadEx;
        addRequirements(servoSubsystem);
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void execute() {
        if (gamepadEx.getButton(GamepadKeys.Button.DPAD_DOWN))
        {
            //intakeSubsystem.start();
            servoSubsystem.start();
        }
        else if (gamepadEx.getButton(GamepadKeys.Button.DPAD_UP)){
            servoSubsystem.stop();
           //intakeSubsystem.stop();
        }
        super.execute();
    }

    @Override
    public void end(boolean interrupted) {
        servoSubsystem.stop();
        //intakeSubsystem.stop();
        super.end(interrupted);
    }

    @Override
    public boolean isFinished() {
        return super.isFinished();
    }
}
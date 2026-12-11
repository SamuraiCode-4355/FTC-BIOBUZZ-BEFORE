package org.firstinspires.ftc.teamcode;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.button.Trigger;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import java.util.List;
import org.firstinspires.ftc.teamcode.Camera.CamaraSubsystem;
import org.firstinspires.ftc.teamcode.Chasis.ChasisCommand;
import org.firstinspires.ftc.teamcode.Chasis.ChasisSusbystem;
import org.firstinspires.ftc.teamcode.ChasisPruebas.ChasisPruebasSubsystem;
import org.firstinspires.ftc.teamcode.Intake.Arm.IntakeArmCommand;
import org.firstinspires.ftc.teamcode.Intake.Arm.IntakeArmSubsystem;
import org.firstinspires.ftc.teamcode.Intake.IntakeCommand;
import org.firstinspires.ftc.teamcode.Intake.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.Intake.servo.IntakeServoCommand;
import org.firstinspires.ftc.teamcode.Intake.servo.IntakeServoSubsystem;
import org.firstinspires.ftc.teamcode.Shooter.ShooterCommand;
import org.firstinspires.ftc.teamcode.Shooter.ShooterSubsystem;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.pedro.Drawing;

@TeleOp
public class RobotContainer extends CommandOpMode {

    //----------------------------/Variables/----------------------

    GamepadEx driverController;
    GamepadEx mechanismController;

    ChasisSusbystem chasisSusbystem;
    ChasisPruebasSubsystem chasisPruebasSubsystem;

    IntakeSubsystem intakeSubsystem;
    ShooterSubsystem shooterSubsystem;
    IntakeServoSubsystem intakeServoSubsystem;
    ConfigureIMU configureIMU;
    CamaraSubsystem camaraSubsystem;
    IntakeArmSubsystem intakeArmSubsystem;
    Follower follower;
    List<LynxModule> hubs;
    ElapsedTime loopTimer = new ElapsedTime();

    @Override
    public void initialize() {

        //----------------------------/Controllers/----------------------

        // Bulk caching: una lectura por hub en cada loop (loop más rápido = PID del shooter más estable)
        hubs = hardwareMap.getAll(LynxModule.class);
        for (LynxModule hub : hubs) hub.setBulkCachingMode(LynxModule.BulkCachingMode.MANUAL);

        driverController = new GamepadEx(gamepad1);
        mechanismController = new GamepadEx(gamepad2);

        //----------------------------/Subsystems/----------------------

        configureIMU = new ConfigureIMU(hardwareMap);
        chasisPruebasSubsystem = new ChasisPruebasSubsystem(hardwareMap);
        chasisSusbystem = new ChasisSusbystem(hardwareMap, configureIMU, driverController);

        camaraSubsystem = new CamaraSubsystem(hardwareMap, telemetry);
        intakeSubsystem = new IntakeSubsystem(hardwareMap);
        shooterSubsystem = new ShooterSubsystem(hardwareMap);
        intakeServoSubsystem = new IntakeServoSubsystem(hardwareMap);
        intakeArmSubsystem = new IntakeArmSubsystem(hardwareMap);

        Drawing.init();
        follower = Constants.create(hardwareMap);
        follower.setPose(new Pose(60.00, 9.639, 0));

        telemetry.update();

        //----------------------------/Commands-Executors/----------------------

        new Trigger(() ->
                driverController.wasJustPressed(GamepadKeys.Button.X)
        ).whenActive(new InstantCommand(() -> configureIMU.resetImu()));

        new Trigger(() ->
                driverController.wasJustPressed(GamepadKeys.Button.Y)
        ).whenActive(new InstantCommand(() -> {
            boolean newState = !chasisSusbystem.isLockEnabled();
            chasisSusbystem.setLock(newState);
        }));

        chasisSusbystem.setDefaultCommand(
                new ChasisCommand(chasisSusbystem, driverController));

//        chasisPruebasSubsystem.setDefaultCommand(
//                  new ChasisPruebasCommand(chasisPruebasSubsystem, driverController));


        //----------------------------/Intake/----------------------
                new Trigger(() ->
                        driverController.getTrigger(GamepadKeys.Trigger.LEFT_TRIGGER) > 0.1
                ).whenActive(new IntakeCommand(intakeSubsystem, shooterSubsystem, driverController, false));

                new Trigger(() ->
                        driverController.getButton(GamepadKeys.Button.LEFT_BUMPER)
                ).whileActiveContinuous(new IntakeCommand(intakeSubsystem, shooterSubsystem, driverController, true));


        //----------------------------/Shooter/----------------------

        new Trigger(() ->
                  driverController.getTrigger(GamepadKeys.Trigger.RIGHT_TRIGGER) > 0.1
          ).whileActiveContinuous(new ShooterCommand(shooterSubsystem, intakeSubsystem, driverController, false)); // RT = pegado al perímetro
                new InstantCommand(() -> shooterSubsystem.setTargetVelocity(0), shooterSubsystem);

        new Trigger(() ->
                driverController.getButton(GamepadKeys.Button.RIGHT_BUMPER)
        ).whileActiveContinuous(new ShooterCommand(shooterSubsystem, intakeSubsystem, driverController, true)); // RB = mitad
                new InstantCommand(() -> shooterSubsystem.setTargetVelocity(0), shooterSubsystem);

        //----------------------------/FLOWER/----------------------
//        new Trigger(() ->
//                driverController.getButton(GamepadKeys.Button.DPAD_DOWN)
//        ).whenActive(new IntakeServoCommand(intakeServoSubsystem, intakeSubsystem, driverController)
//        );
//
//        new Trigger(() ->
//                driverController.getButton(GamepadKeys.Button.DPAD_UP)
//        ).whenActive(new IntakeServoCommand(intakeServoSubsystem, intakeSubsystem, driverController)
//        );

        new Trigger(() ->
                driverController.getButton(GamepadKeys.Button.DPAD_LEFT)
        ).whileActiveContinuous(new IntakeArmCommand(intakeArmSubsystem, driverController, true));

        new Trigger(() ->
                driverController.getButton(GamepadKeys.Button.DPAD_RIGHT)
        ).whileActiveContinuous(new IntakeArmCommand(intakeArmSubsystem, driverController, false));
    }


    //----------------------------/Telemetry/----------------------

    public void run() {
        for (LynxModule hub : hubs) hub.clearBulkCache();
        telemetry.addData("Loop ms", loopTimer.milliseconds());
        loopTimer.reset();
        driverController.readButtons();
        mechanismController.readButtons();

        telemetry.addData("Heading Lock", chasisSusbystem.isLockEnabled() ? "ACTIVADO" : "DESACTIVADO");
        telemetry.addData("Heading", configureIMU.getHeading(AngleUnit.DEGREES));
        telemetry.addData("RX", chasisSusbystem.getOutPID());
        telemetry.addData("Shooter RPM", shooterSubsystem.getVelocity());
        telemetry.addData("Shooter objetivo", shooterSubsystem.getTargetVelocity());
        telemetry.addData("Arm Position", intakeArmSubsystem.getPosition());
        telemetry.addData("Intake RPM", intakeSubsystem.getVelocity());

        follower.update();
        Drawing.drawRobot(follower.pose());
        Drawing.sendPacket();

        telemetry.update();

        super.run();
    }
}
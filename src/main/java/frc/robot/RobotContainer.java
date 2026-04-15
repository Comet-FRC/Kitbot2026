package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.commands.Drive;
import frc.robot.commands.Eject;
import frc.robot.commands.Intake;
import frc.robot.commands.LaunchSequence;
import frc.robot.controllers.CometXboxController;
import frc.robot.subsystems.Drivetrain;
import frc.robot.subsystems.FuelSystem;

public class RobotContainer {
  private Drivetrain drivetrain;
  private FuelSystem fuelSystem;

  private CometXboxController controller;

  public RobotContainer() {
    drivetrain = new Drivetrain();
    fuelSystem = new FuelSystem();

    controller = new CometXboxController(0);

    configureBindings();
  }

  private void configureBindings() {
    drivetrain.setDefaultCommand(new Drive(
        () -> -controller.getLeftY(),
        () -> -controller.getRightX(),
        drivetrain));

    fuelSystem.setDefaultCommand(fuelSystem.run(() -> fuelSystem.stop()));

    controller.rightBumper().whileTrue(new Intake(fuelSystem));
    controller.leftBumper().whileTrue(new LaunchSequence(fuelSystem));
    controller.a().whileTrue(new Eject(fuelSystem));

    controller.x().whileTrue(fuelSystem.run(() -> fuelSystem.resetLauncherVoltage()));
    controller.up().whileTrue(fuelSystem.run(() -> fuelSystem.adjustLauncherVoltage(0.05)));
    controller.down().whileTrue(fuelSystem.run(() -> fuelSystem.adjustLauncherVoltage(-0.05)));

    controller.y().onTrue(drivetrain.runOnce(() -> drivetrain.toggleDrive()));
  }

  public Command getAutonomousCommand() {
    return Commands.print("No autonomous command configured");
  }
}
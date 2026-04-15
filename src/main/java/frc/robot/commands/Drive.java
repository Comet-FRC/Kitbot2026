package frc.robot.commands;

import java.util.function.DoubleSupplier;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Drivetrain;

public class Drive extends Command {
  private DoubleSupplier speed, rotation;
  private Drivetrain drivetrain;

  public Drive(DoubleSupplier speed, DoubleSupplier rotation, Drivetrain drivetrain) {
    this.speed = speed;
    this.rotation = rotation;
    this.drivetrain = drivetrain;
    addRequirements(drivetrain);
  }

  @Override
  public void initialize() {}

  @Override
  public void execute() {
    drivetrain.drive(speed.getAsDouble() / 2, rotation.getAsDouble() / 2);
  }

  @Override
  public void end(boolean interrupted) {
    drivetrain.drive(0, 0);
  }

  @Override
  public boolean isFinished() {
    return false;
  }
}
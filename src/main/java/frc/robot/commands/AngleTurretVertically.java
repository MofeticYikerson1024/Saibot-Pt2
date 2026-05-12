// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.TurretSubsystem;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class AngleTurretVertically extends Command {
  /** Creates a new RaiseTurret. */

  private final TurretSubsystem turretSub;
  private boolean direction;

  public AngleTurretVertically(boolean up) {
    turretSub = TurretSubsystem.getInstance();
    addRequirements(turretSub);
    direction = up;
    // Use addRequirements() here to declare subsystem dependencies.
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {}

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    if (direction) {
      turretSub.runPivotMotor(.2);
    }
    else {
      turretSub.runPivotMotor(-.2);
    }
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    turretSub.runPivotMotor(0);
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    if (turretSub.getPivoterPosition() <= 1 && !direction) {
      return true;
    }
    else {
      return false;
    }
  }
}

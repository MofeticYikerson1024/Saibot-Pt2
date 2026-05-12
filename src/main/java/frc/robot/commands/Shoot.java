// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants.ShooterConstants;
import frc.robot.subsystems.ShooterSubsystem;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class Shoot extends Command {
  /** Creates a new Shoot. */
  double angleRad;
  private ShooterSubsystem shooterSub;

  double top;
  double left;
  double right;

  public Shoot(double angleDeg) {
    // degrees with 0 being the x axis, CCW rotation
    if (angleDeg == 1000) {
      angleRad = 1000;
    }
    else {
      angleRad = Math.toRadians(angleDeg);
    }

    shooterSub = ShooterSubsystem.getInstance();
    addRequirements(shooterSub);

    // Use addRequirements() here to declare subsystem dependencies.
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
    top = Math.cos(angleRad-(Math.PI/2));
    left = Math.cos(angleRad-((7/6)*Math.PI));
    right = Math.cos(angleRad-((11/6)*Math.PI));

    double min = Math.min(top, Math.min(left, right));

    if (angleRad == 1000) {
      top = 2200;
      left = 2200;
      right = 2200;
    }
    else {
      top = (top-min+ShooterConstants.baseSpeed)*ShooterConstants.maxSpeed;
      left = (left-min+ShooterConstants.baseSpeed)*ShooterConstants.maxSpeed;
      right = (right-min+ShooterConstants.baseSpeed)*ShooterConstants.maxSpeed;
    }

    
  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    shooterSub.setTopVelocityTarget(top);
    shooterSub.setLeftVelocityTarget(left);
    shooterSub.setRightVelocityTarget(right);
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    shooterSub.setTopVelocityTarget(0);
    shooterSub.setLeftVelocityTarget(0);
    shooterSub.setRightVelocityTarget(0);
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return false;
  }
}

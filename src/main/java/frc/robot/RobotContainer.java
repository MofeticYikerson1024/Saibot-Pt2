// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.CommandScheduler;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import frc.robot.Constants.OperatorConstants;
import frc.robot.commands.AngleTurretVertically;
import frc.robot.commands.Autos;
import frc.robot.commands.FeedShooter;
import frc.robot.commands.RotateTurret;
import frc.robot.commands.Shoot;


/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and trigger mappings) should be declared here.
 */
public class RobotContainer {
  // The robot's subsystems and commands are defined here...

  /** The container for the robot. Contains subsystems, OI devices, and commands. */
  public RobotContainer() {
    // Configure the trigger bindings
    // CommandScheduler.getInstance().setDefaultCommand(swerveSubsystem, swerveCMD);

    configureBindings();
  }



  private void configureBindings() {
    OperatorConstants.pancakeUp.whileTrue(new AngleTurretVertically(true));
    OperatorConstants.pancakeDown.whileTrue(new AngleTurretVertically(false));

    OperatorConstants.pancakeRight.whileTrue(new RotateTurret(true));
    OperatorConstants.pancakeLeft.whileTrue(new RotateTurret(false));

    OperatorConstants.button1.whileTrue(new Shoot(1000));

    OperatorConstants.button2.whileTrue(new FeedShooter());

  }

  /**
   * Use this to pass the autonomous command to the main {@link Robot} class.
   *
   * @return the command to run in autonomous
   */
  public Command getAutonomousCommand() {
    // An example command will be run in autonomous
    return Autos.exampleAuto();
  }
}

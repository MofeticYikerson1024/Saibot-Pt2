// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class PivoterSubsystem extends SubsystemBase {
  /** Creates a new PivoterSubsystem. */

  private SparkFlex leftPivotMotor;
  private SparkFlex rightPivotMotor;

  private RelativeEncoder leftEncoder;

  public PivoterSubsystem() {
    leftPivotMotor = new SparkFlex(1, MotorType.kBrushless);
    rightPivotMotor = new SparkFlex(2, MotorType.kBrushless);

    leftEncoder = leftPivotMotor.getEncoder();
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}

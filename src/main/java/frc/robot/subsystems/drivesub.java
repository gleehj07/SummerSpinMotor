// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix.motorcontrol.can.WPI_VictorSPX;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.driveconstant;

public class drivesub extends SubsystemBase {
  /** Creates a new drivesub. */
  private WPI_VictorSPX leftmaster = new WPI_VictorSPX(driveconstant.leftmain_id);
  private WPI_VictorSPX leftslave = new WPI_VictorSPX(driveconstant.leftfollower_id);
  private WPI_VictorSPX rightmaster = new WPI_VictorSPX(driveconstant.rightmain_id);
  private WPI_VictorSPX rightslave = new WPI_VictorSPX(driveconstant.rightfollower_id);
  public drivesub() {
   leftslave.follow(leftmaster);
    rightslave.follow(rightmaster);
    // leftmaster.setInverted(true);
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
  public void tankdrive(double leftinput, double rightinput){
    leftmaster.set(leftinput);
    rightmaster.set(rightinput);
  }
}

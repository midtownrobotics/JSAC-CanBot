// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj.Compressor;
import edu.wpi.first.wpilibj.PneumaticsModuleType;
import edu.wpi.first.wpilibj.Solenoid;
import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.shuffleboard.Shuffleboard;
import edu.wpi.first.wpilibj.shuffleboard.ShuffleboardTab;
import edu.wpi.first.wpilibj2.command.CommandScheduler;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;

/**
 * This is a sample program showing the use of the solenoid classes during
 * operator control. Three
 * buttons from a joystick will be used to control two solenoids: One button to
 * control the position
 * of a single solenoid and the other two buttons to control a double solenoid.
 * Single solenoids can
 * either be on or off, such that the air diverted through them goes through
 * either one channel or
 * the other. Double solenoids have three states: Off, Forward, and Reverse.
 * Forward and Reverse
 * divert the air through the two channels and correspond to the on and off of a
 * single solenoid,
 * but a double solenoid can also be "off", where the solenoid will remain in
 * its default power off
 * state. Additionally, double solenoids take up two channels on your PCM
 * whereas single solenoids
 * only take a single channel.
 */
public class Robot extends TimedRobot {
  private final CommandXboxController m_controller = new CommandXboxController(0);

  // Solenoid corresponds to a single solenoid.
  // In this case, it's connected to channel 0 of a PH with the default CAN ID.
  private final Solenoid m_solenoid = new Solenoid(PneumaticsModuleType.CTREPCM, 0);

  private final Compressor m_compressor = new Compressor(PneumaticsModuleType.CTREPCM);

  private final Trigger kSolenoidButton = m_controller.a();

  static final int kDoubleSolenoidForwardButton = 2;
  static final int kDoubleSolenoidReverseButton = 3;

  /** Called once at the beginning of the robot program. */
  public Robot() {
    // Publish elements to shuffleboard.
    ShuffleboardTab tab = Shuffleboard.getTab("Pneumatics");
    tab.add("Single Solenoid", m_solenoid);
    tab.add("Compressor", m_compressor);

    // Get compressor current draw.
    tab.addDouble("Compressor Current", m_compressor::getCurrent);
    // Get whether the compressor is active.
    tab.addBoolean("Compressor Active", m_compressor::isEnabled);
    // Get the digital pressure switch connected to the PCM/PH.
    tab.addBoolean("Pressure Switch", m_compressor::getPressureSwitchValue);

    configureBindings();
  }

  public void configureBindings() {
    kSolenoidButton.onTrue(new InstantCommand(() -> m_solenoid.set(true)));
    kSolenoidButton.onFalse(new InstantCommand(() -> m_solenoid.set(false)));
  }

  @Override
  public void teleopPeriodic() {
    CommandScheduler.getInstance().run();
    m_compressor.enableDigital();
  }
}

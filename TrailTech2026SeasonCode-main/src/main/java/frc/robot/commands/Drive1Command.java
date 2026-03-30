// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.DriveSubsystem;
import edu.wpi.first.math.kinematics.ChassisSpeeds;
import edu.wpi.first.wpilibj.Timer;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class Drive1Command extends Command {
  /** Creates a new Drive1Command. */

  Timer timer = new Timer();
  double m_x;
  double m_xs;
  double m_y;
  double m_ys;
  double m_r;
  double m_rs;
  DriveSubsystem m_driveSubsystem;
  public Drive1Command(DriveSubsystem driveSubsystem, double x, double m_xs, double m_y, double m_ys, double m_r, double m_rs) {
    m_driveSubsystem = driveSubsystem;
    addRequirements(driveSubsystem);
    m_x = x;
    this.m_xs = m_xs;
    this.m_y = m_y;
    this.m_ys = m_ys;
    this.m_r = m_r;
    this.m_rs = m_rs;
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
    timer.reset();
    timer.start();
  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    m_driveSubsystem.drive(m_xs, m_ys, m_rs, false);
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    m_driveSubsystem.drive(0,0,0, false);
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    if (m_xs != 0) {
      if (m_ys != 0) {
        if (m_xs > 0 && m_ys > 0) {
          return m_driveSubsystem.getPose().getX() >= m_x && m_driveSubsystem.getPose().getY() >= m_y;
        } else if (m_xs > 0) {
          return m_driveSubsystem.getPose().getX() >= m_x && m_driveSubsystem.getPose().getY() <= m_y;
        } else if (m_ys > 0) {
          return m_driveSubsystem.getPose().getX() <= m_x && m_driveSubsystem.getPose().getY() >= m_y;
        } else {
          return m_driveSubsystem.getPose().getX() <= m_x && m_driveSubsystem.getPose().getY() <= m_y;
        }
      } else {
        if (m_xs > 0) {
          return m_driveSubsystem.getPose().getX() >= m_x;
        } else {
          return m_driveSubsystem.getPose().getX() <= m_x;
        }
      }
    } else if(m_ys != 0) {
      if (m_ys > 0) {
        return m_driveSubsystem.getPose().getY() >= m_y;
      } else {
        return m_driveSubsystem.getPose().getY() <= m_y;
      }
    } else {
      if (m_rs > 0) {
        return m_driveSubsystem.getRot() >= m_r;
      } else {
        return m_driveSubsystem.getRot() <= m_r;
      }
    }
  }
}

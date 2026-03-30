// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.subsystems.HopperSubsystem;
import frc.robot.subsystems.ChuteSubsystem;
import frc.robot.subsystems.LauncherSubsystem;
import frc.robot.subsystems.LimelightSubsystem;
import frc.robot.subsystems.IntakeModuleSubsystem;
import edu.wpi.first.wpilibj.Timer;

//You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class FullOuttakeCommand extends Command {
  private HopperSubsystem hopper;
  private ChuteSubsystem chute;
  private LauncherSubsystem launcher;
  private IntakeModuleSubsystem intake;

  private int rollerVelo;
  private double chuteSpeed;
  private int launcherVelo;

  private Timer timer = new Timer();

  public FullOuttakeCommand(HopperSubsystem hopper, ChuteSubsystem chute, LauncherSubsystem launcher, int rollerVelo, double chuteSpeed, int launcherVelo, IntakeModuleSubsystem intake) {
    this.hopper = hopper;
    this.chute = chute;
    this.launcher = launcher;
    this.intake = intake;

    addRequirements(hopper, chute, launcher, intake);

    this.rollerVelo = rollerVelo;
    this.chuteSpeed = chuteSpeed;
    this.launcherVelo = launcherVelo;
  }

  @Override
  public void initialize() {
    timer.reset();
    timer.start();
  }

  @Override
  public void execute() {
    if(timer.hasElapsed(2)) {
      hopper.setRollerVelocity(rollerVelo);
      chute.setChuteSpeed(chuteSpeed);
    }
    launcher.setVelocity(launcherVelo);
    if(timer.hasElapsed(5)) {
      intake.setIntakeModuleUpPlus();
    }
  }

  @Override
  public void end(boolean interrupted) {
    hopper.stopRoller();
    chute.setChuteSpeed(0);
    launcher.stop();
  }

  @Override
  public boolean isFinished() {
    return timer.hasElapsed(10);
  }
}
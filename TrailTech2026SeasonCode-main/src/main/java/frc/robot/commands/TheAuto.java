// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import edu.wpi.first.math.geometry.Pose2d;
import frc.robot.subsystems.DriveSubsystem;
import frc.robot.subsystems.IntakeModuleSubsystem;
import frc.robot.subsystems.IntakeSubsystem;
import frc.robot.subsystems.HopperSubsystem;
import frc.robot.subsystems.ChuteSubsystem;
import frc.robot.subsystems.LauncherSubsystem;
import frc.robot.subsystems.LimelightSubsystem;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.wpilibj2.command.Commands;

// NOTE:  Consider using this command inline, rather than writing a subclass.  For more
// information, see:
// https://docs.wpilib.org/en/stable/docs/software/commandbased/convenience-features.html
public class TheAuto extends SequentialCommandGroup {
  /** Creates a new TheAuto. */
  public TheAuto(DriveSubsystem driveSubsystem, IntakeModuleSubsystem intakeModuleSubsystem, IntakeSubsystem intakeSubsystem, LimelightSubsystem limelightFront, LimelightSubsystem limelightBack, HopperSubsystem hopperSubsystem, ChuteSubsystem chuteSubsystem, LauncherSubsystem launcherSubsystem) {
    // Add your commands in the addCommands() call, e.g.
    // addCommands(new FooCommand(), new BarCommand());
    addCommands(
      Commands.runOnce(() -> driveSubsystem.resetPose(new Pose2d(0,0, new Rotation2d(0))), driveSubsystem),
      new Drive1Command(driveSubsystem, 1.9, 0.3, 0, 0, 0, 0),
      Commands.runOnce(() -> intakeModuleSubsystem.setIntakeModuleDown(), intakeModuleSubsystem),
      Commands.runOnce(() -> intakeSubsystem.setIntakeSpeed(-10), intakeSubsystem),
      new Drive1Command(driveSubsystem, 2.9, 0.08, 0, 0, 0, 0),
      new Drive1Command(driveSubsystem, 2.7, -0.08, 0, 0, 0, 0),
      new Drive1Command(driveSubsystem, 2.5, -0.08, 0.25, 0.08, 0, 0),
      new Drive1Command(driveSubsystem, 2.9, 0.08, 0.25, 0, 0, 0),
      new Drive1Command(driveSubsystem, 2.2, -0.2, 0.25, 0, 0, 0),
      Commands.runOnce(() -> intakeSubsystem.stopIntake(), intakeSubsystem),
      new Drive1Command(driveSubsystem, 2.2, 0, 0.25, 0, -20, -0.2),
      //new LimelightFrontCenterAutoCommand(limelightFront, limelightBack, driveSubsystem),
      new FullOuttakeCommand(hopperSubsystem, chuteSubsystem, launcherSubsystem, -5000, 0.8, 0, intakeModuleSubsystem)
    );
  }
}

package frc.robot;

import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj.DriverStation;

public class MatchTimer {
    private Timer timer = new Timer();
    private boolean RedWin = true;
    private String period = "Auto";
    public MatchTimer() {
        timer.reset();
        timer.start();
    }

    public void StartTimer() {
        timer.reset();
        timer.start();
    }

    public void SetAutoWinner(boolean RedWin) {
        try {
            this.RedWin = DriverStation.getMatchType() != DriverStation.MatchType.None && DriverStation.getMatchTime() > 0 && DriverStation.getGameSpecificMessage().contains("A") && DriverStation.getAlliance().get() == DriverStation.Alliance.Red;
        } catch (Exception e) {}
    }

    public String GetPeriodTime() {
        try {
            double time = timer.get();

            if (time <= 20.0) {
                return "Auto: " + (20 - time);
            } else if (time <= 23.0) {
                return "Grace: " + (23 - time);
            } else if (time <= 33.0) {
                return "Transition: " + (33 - time);
            } else if (time <= 58.0) {
                if (RedWin ^ DriverStation.getAlliance().get() == DriverStation.Alliance.Red) {
                    return "S1 Us Active: " + (58 - time);
                } else {
                    return "S1 Them: " + (58 - time);
              }
            } else if (time <= 83.0) {
                if (RedWin ^ DriverStation.getAlliance().get() == DriverStation.Alliance.Blue) {
                    return "S1 Us Active: " + (83 - time);
                } else {
                    return "S1 Them: " + (83 - time);
                }
            } else if (time <= 108.0) {
                if (RedWin ^ DriverStation.getAlliance().get() == DriverStation.Alliance.Red) {
                    return "S1 Us Active: " + (108 - time);
                } else {
                    return "S1 Them: " + (108 - time);
                }
            } else if (time <= 133.0) {
                if (RedWin ^ DriverStation.getAlliance().get() == DriverStation.Alliance.Blue) {
                    return "S1 Us Active: " + (133 - time);
             } else {
                   return "S1 Them: " + (133 - time);
                } 
            } else if (time <= 163.0) {
                return "End Game: " + (163 - time);
            } else {
                return "Overtime: " + (time - 163);
            }
        } catch (Exception e) {
            return "Error";
        }
    }

    public String GetTime() {
        double time = timer.get();

        return "Total Match Time: " + (163 - time);
    }
}

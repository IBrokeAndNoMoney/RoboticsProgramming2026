package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;

import com.ctre.phoenix6.controls.VelocityVoltage;

import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class ShooterSubsystem extends SubsystemBase {
    //UPDATE: the right motor controller class is TalonFX and that has the RPM controls
    // I had to install the phoenix6 dependencies which I didn't know I had to do
    
    //I set the value of kMotorRPM = Revolutions.per(Minute).of(500); This should be equal to 500 rpm
    private TalonFX m_motorTalonFX = new TalonFX(0);

    public ShooterSubsystem () {}

    public Command SpinShooterMotor(AngularVelocity angularVelocity){
        return runOnce(() -> m_motorTalonFX.setControl(new VelocityVoltage(angularVelocity)));
    }

    public Command StopShooterMotor(){
        return runOnce(() -> m_motorTalonFX.stopMotor());
    }
}

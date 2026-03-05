
    package frc.robot;

import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkFlex;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkFlexConfig;

//import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
public class intake {
    // public double targetY = LimelightHelpers.getTY("limelight"); 
    // public double targetX = LimelightHelpers.getTX("limelight"); 
     public double acceleration=.1;
     public SparkFlex updownmotor1 = new SparkFlex(4, MotorType.kBrushless);
      public SparkFlex updownmotor2 = new SparkFlex(5, MotorType.kBrushless);
     public SparkFlex pickupmotor = new SparkFlex(6, MotorType.kBrushless);
     public double speedin=.30;
     @SuppressWarnings("removal")
    public void updateAccleration()
     {
     SparkFlexConfig config = new SparkFlexConfig();
     config.openLoopRampRate(acceleration); 
     config.closedLoopRampRate(acceleration);
    updownmotor1.configure(config,ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    updownmotor2.configure(config,ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
     pickupmotor.configure(config,ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
     //SmartDashboard.putNumber(null, acceleration);
     }
    public void updateIntakeSpeed()
     {
     pickupmotor.set(speedin);
     //SmartDashboard.putNumber(null, acceleration);
     }
     public void increaseAcceleration()
     {
        if(acceleration<1)
        {
            acceleration+=.01;
        }
        if(acceleration<0)
        {
            acceleration=0.01;
        }
        updateAccleration();
     }
     public void decreaseAcceleration()
     {
        if(acceleration>0)
        {
            acceleration-=.01;
        }
        if(acceleration<0)
        {
            acceleration=0;
        }
        updateAccleration();
     }

     public void increaseIntakeSpeed()
     {
        if(speedin<1)
        {
            speedin+=.01;
        }
        if(speedin<0)
        {
            speedin=0.01;
        }
        updateIntakeSpeed();
     }
     public void decreaseIntakeSpeed()
     {
        if(speedin>0)
        {
            speedin-=.01;
        }
        if(speedin<0)
        {
            speedin=0;
        }
        updateIntakeSpeed();
     }
     
     


    public void up()
    {
        double revolutionsup = updownmotor1.getEncoder().getPosition();
        double degreesup = revolutionsup * 360.0;
        while(degreesup!=90)
        {
        updownmotor1.set(.1);
        updownmotor2.set(.1);
        }
    }
    public void down()
    {
        double revolutionsdown = updownmotor1.getEncoder().getPosition();
        double degreesdown= revolutionsdown * 360.0;
        while(degreesdown!=0)
        {
        updownmotor1.set(-.1);
        updownmotor2.set(-.1);
        }
    }
}


package Vehicles;

import Exceptions.*;

public abstract class AirVehicle extends Vehicle
{
    private double maxAltitude;

    public AirVehicle(String id, String model, double maxSpeed,double currentMileage, double maxAltitude) throws InvalidOperationException
    {
        super(id,model,maxSpeed,currentMileage);
        this.maxAltitude = maxAltitude;
    }

    public double getMaxAltitude()
    {
        return maxAltitude;
    }

    @Override
    public double estimateJourneyTime(double distance) throws InvalidOperationException
    {
        if (distance<0)
        {
            throw new InvalidOperationException("Distance negative error");
        }
        double speed=getMaxSpeed();
        double baseTime = distance/ speed;
        return baseTime * 0.95;

    }

}

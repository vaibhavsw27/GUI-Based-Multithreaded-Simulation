package Vehicles;

import Exceptions.*;
import Interfaces.*;

public class Car extends LandVehicle implements FuelConsumable, PassengerCarrier, Maintainable {
    private double fuelLevel;
    private int passengerCapacity = 5;
    private int currentPassengers;
    private boolean maintenanceNeeded;
    private int maintenanceCount = 0;

    public Car(String id, String model, double maxSpeed,double currentMileage, int numWheels) throws InvalidOperationException
    {
        super(id, model, maxSpeed,currentMileage, numWheels);
        this.fuelLevel = 0;
        this.currentPassengers = 0;
        this.maintenanceNeeded = false;
    }

    @Override
    public void move(double distance) throws InvalidOperationException, InsufficientFuelException {
        if (distance < 0)
        {
            throw new InvalidOperationException("Distance negative error");
        }

        double fuel_needed = distance / calculateFuelEfficiency();

        if (fuelLevel < fuel_needed)
        {
            throw new InsufficientFuelException("Fuel not enough");
        }

        fuelLevel = fuelLevel - fuel_needed;//using the fuel
        addMileage(distance);

        //info
        System.out.println("“Driving on road...");
        System.out.println("Distance on road in km- " + distance);
        System.out.println("Fuel used- " + fuel_needed);
        System.out.println("Fuel left- " + fuelLevel);
        System.out.println("Passengers on board- " + currentPassengers);

    }

    //car efficiency
    @Override
    public double calculateFuelEfficiency()
    {
        return 15.0;
    }

    @Override
    public double getFuelLevel()
    {
        return fuelLevel;
    }


    @Override
    public void refuel(double fuelamt) throws InvalidOperationException
    {
        if (fuelamt<0)
        {
            throw new InvalidOperationException("Invalid refuel amount");
        }

        fuelLevel += fuelamt;
    }

    @Override
    public double consumeFuel(double distance) throws InsufficientFuelException
    {
        double fuel_needed = distance / calculateFuelEfficiency();
        if (fuelLevel < fuel_needed)
        {
            throw new InsufficientFuelException("Not enough fuel");
        }
        fuelLevel=fuelLevel-fuel_needed;
        return fuel_needed;
    }

    //functions related to passengers
    @Override
    public void boardPassengers(int pcount) throws OverloadException,InvalidOperationException
    {
        if (pcount>passengerCapacity)
        {
            throw new InvalidOperationException("Cant add more passengers than the capacity itself");
        }
        if (currentPassengers+pcount > passengerCapacity)
        {
            throw new OverloadException("Passenger overload in Car");
        }
        currentPassengers=currentPassengers+pcount;
    }

    @Override
    public void disembarkPassengers(int pcount) throws InvalidOperationException
    {
        if (pcount>currentPassengers)
        {
            throw new InvalidOperationException("Cannot remove more passengers than present");
        }
        currentPassengers=currentPassengers- pcount;
    }

    @Override
    public int getPassengerCapacity()
    {
        return passengerCapacity;
    }

    @Override
    public int getCurrentPassengers()
    {
        return currentPassengers;
    }

    //maintainence issues
    @Override
    public void scheduleMaintenance()
    {
        maintenanceNeeded = true;
    }
    @Override
    public boolean needsMaintenance()
    {
        double mileage = getCurrentMileage();
        double nextThreshold = (maintenanceCount + 1) * 10000;
        return mileage >= nextThreshold;
    }

    @Override
    public void performMaintenance()
    {
        maintenanceNeeded=false;
        System.out.println("The car- "+getId());
        System.out.println("Has been maintained");
        maintenanceCount++;
    }
}

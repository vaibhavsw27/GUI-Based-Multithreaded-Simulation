package Vehicles;

import Exceptions.*;
import Interfaces.*;

public class Airplane extends AirVehicle implements FuelConsumable,PassengerCarrier,CargoCarrier,Maintainable
{
    private double fuelLevel;
    private final int passengerCapacity = 200;
    private int currentPassengers;
    private final double cargoCapacity = 10000.0;
    private double currentCargo;
    private boolean maintenanceNeeded;
    private int maintenanceCount = 0;

    public Airplane(String id, String model, double maxSpeed,double currentMileage, double maxAltitude) throws InvalidOperationException {
        super(id, model, maxSpeed,currentMileage, maxAltitude);
        this.fuelLevel = 0;
        this.currentPassengers = 0;
        this.currentCargo = 0;
        this.maintenanceNeeded = false;
    }


    @Override
    public void move(double distance) throws InvalidOperationException, InsufficientFuelException
    {
        if (distance < 0)
        {
            throw new InvalidOperationException("Distance cannot be negative");
        }

        double fuel_needed = distance / calculateFuelEfficiency();

        if (fuelLevel < fuel_needed)
        {
            throw new InsufficientFuelException("Insufficient fuel for journey");
        }

        fuelLevel = fuelLevel - fuel_needed; // Using the fuel
        addMileage(distance);

        // Info with required message format
        System.out.println("Flying at " + getMaxAltitude() + " meters");
        System.out.println("Distance traveled in air- " + distance + " km");
        System.out.println("Fuel used- " + fuel_needed + " liters");
        System.out.println("Fuel remaining- " + fuelLevel + " liters");
        System.out.println("Passengers on board- " + currentPassengers);
        System.out.println("Current cargo load- " + currentCargo + " kg");

    }

    @Override
    public double calculateFuelEfficiency()
    {
        return 5.0;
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
            throw new OverloadException("Passenger overload in Airplane");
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


    //cargo operations
    @Override
    public void loadCargo(double weight) throws OverloadException, InvalidOperationException
    {
        if (weight <0)
        {
            throw new InvalidOperationException("Cargo weight cant be negative");
        }
        if (currentCargo + weight >cargoCapacity)
        {
            throw new OverloadException("There is a cargo overload");
        }
        currentCargo = currentCargo + weight;
    }

    @Override
    public void unloadCargo(double weight) throws InvalidOperationException
    {
        if (weight < 0)
        {
            throw new InvalidOperationException("Cargo weight cant be negative");
        }

        if (weight > currentCargo)
        {
            throw new InvalidOperationException("Cannot remove more weight than there already is");
        }
        currentCargo = currentCargo - weight;
    }


    @Override
    public double getCargoCapacity()
    {
        return cargoCapacity;
    }

    @Override
    public double getCurrentCargo()
    {
        return currentCargo;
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
        System.out.println("The Airplane- "+getId());
        System.out.println("Has been maintained");
        maintenanceCount++;
    }

    public double getMaxAltitude()
    {
        return super.getMaxAltitude();
    }



}

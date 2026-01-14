package Vehicles;

import Exceptions.InsufficientFuelException;
import Exceptions.InvalidOperationException;



public abstract class Vehicle implements Comparable<Vehicle>
{
    private String id;
    private String model;
    private double maxSpeed;
    private double currentMileage;

    public Vehicle(String id, String model, double maxSpeed, double currentMileage) throws InvalidOperationException
    {
        if (id == null)
        {
            throw new InvalidOperationException("Vehicle ID cannot be empty");
        }
        this.id = id;
        this.model = model;
        this.maxSpeed = maxSpeed;
        this.currentMileage = currentMileage;
    }

    public abstract void move(double distance) throws InvalidOperationException, InsufficientFuelException;
    public abstract double estimateJourneyTime(double distance) throws InvalidOperationException;


    public abstract double calculateFuelEfficiency();



    public String getId()
    {
        return id;
    }

    public void displayInfo()
    {
        System.out.println("ID- " + id);
        System.out.println("Model-" + model);
        System.out.println("Max Speed- " + maxSpeed );
        System.out.println("Current mileage-" + currentMileage);

    }

    public void addMileage(double dist)
    {
        currentMileage += dist;
    }
    public double getCurrentMileage()
    {
        return currentMileage;
    }

    public double getMaxSpeed()
    {
        return maxSpeed;
    }

    public String getModel()
    {
        return model;
    }

    public int compareTo(Vehicle other)
    {
        return Double.compare(this.calculateFuelEfficiency(),other.calculateFuelEfficiency());
    }

}

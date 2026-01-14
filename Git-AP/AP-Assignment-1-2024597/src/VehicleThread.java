import Vehicles.*;
import Interfaces.*;
import Exceptions.*;

public class VehicleThread extends Thread
{
    private Vehicle vehicle;
    private volatile boolean running = true;
    private volatile boolean paused = false;
    private FleetSimulatorGUI gui;


    public static int highwayDistance = 0;
    public static boolean sync = false;//bool to control synchronization

    public VehicleThread(Vehicle vehicle, FleetSimulatorGUI gui)
    {
        this.vehicle = vehicle;
        this.gui = gui;
    }

    @Override
    public void run()
    {
        while (running)
        {
            try
            {
                if (!paused && vehicle instanceof FuelConsumable)
                {
                    FuelConsumable fuelVehicle = (FuelConsumable) vehicle;

                    if (fuelVehicle.getFuelLevel() > 0.1) //checking if vehicle has fuel
                    {

                        try
                        {
                            vehicle.move(1.0);
                        }
                        catch (InvalidOperationException | InsufficientFuelException e)
                        {
                            continue;
                        }

                        // Race condition handling based on sync flag
                        if (!sync) //unsynced hence race condition
                        {

                            Thread.sleep(5);  // Delay to make race condition visible
                            highwayDistance+=1;
                        }
                        else
                        {
                            //synced hence no race condition
                            synchronized (VehicleThread.class)
                            {
                                highwayDistance+=1;
                            }
                        }

                        Thread.sleep(1000);

                        gui.updateDisplay();
                    }
                }


            }
            catch (InterruptedException e)
            {
                break;
            }
        }
    }

    public void pauseVehicle() {
        paused = true;
    }

    public void resumeVehicle() {
        paused = false;
    }

    public void stopVehicle() {
        running = false;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public boolean isPaused() {
        return paused;
    }

    public boolean isRunning() {
        return running;
    }
}
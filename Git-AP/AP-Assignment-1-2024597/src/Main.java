import Vehicles.*;
import Exceptions.*;
import Interfaces.*;
import java.util.*;
import java.io.*;
import Management.FleetManager;

import javax.swing.*;


public class Main
{
    public static void main(String[] args) throws InvalidOperationException
    {
        Scanner sc = new Scanner(System.in);
        // takes input
        FleetManager fm = new FleetManager();
        boolean flag = true;


        while (flag) // while loop breaks only when you pick option 16 ( exit )
        {
            System.out.println("Fleet Management System");
            System.out.println("1-Add Vehicle");
            System.out.println("2-Remove Vehicle");
            System.out.println("3-Start Journeys");
            System.out.println("4-Refuel Fleet");
            System.out.println("5-Perform Maintenance");
            System.out.println("6-Generate Report on Fleet");
            System.out.println("7-Save Fleet");
            System.out.println("8-Load Fleet");
            System.out.println("9-Search by Type");
            System.out.println("10-Vechiles that require maintainence");
            System.out.println("11-Sort by Speed");
            System.out.println("12-Sort by Model");
            System.out.println("13-Show Fastest Vehicle");
            System.out.println("14-Show Slowest Vehicle");
            System.out.println("15-Show Unique Models");
            System.out.println("16-Exit");
            System.out.println("17-Add passengers");
            System.out.println("18-Disembark passengers");
            System.out.println("19-Load Cargo");
            System.out.println("20-Unload Cargo");
            System.out.println("21-Sorting by fuel efficiency");
            System.out.println("22-Run GUI");




            System.out.print("Choose option number- ");

            int choice = 0;
            try
            {
                choice=sc.nextInt();
                sc.nextLine(); // takes in an option number
            }
            catch (Exception e)
            {
                //if incase the number is negative or invalid
                System.out.println("Input not valid");
                sc.nextLine();
                continue;
            }

            if (choice == 1)// adding
            {
                System.out.println("Enter which type you want- ");
                System.out.println("Car");
                System.out.println("Truck");
                System.out.println("Bus");
                System.out.println("CargoShip");
                System.out.println("AirPlane");
                String type = sc.nextLine();
                System.out.print("Enter ID- ");
                String id = sc.nextLine();
                System.out.print("Enter Model- ");
                String model = sc.nextLine();
                System.out.print("Enter Max Speed- ");

                try
                {
                    double speed = sc.nextDouble();
                    sc.nextLine();

                    if (type.equalsIgnoreCase("Car"))
                    {
                        System.out.print("Enter No of Wheels- ");
                        int wheels = sc.nextInt();
                        sc.nextLine();
                        fm.addVehicle(new Car(id, model, speed,0.00,wheels));
                        System.out.println(model + " Car " + id + " added");
                    }
                    else if (type.equalsIgnoreCase("Bus"))
                    {
                        System.out.print("Enter Num Wheels- ");
                        int wheels = sc.nextInt();
                        sc.nextLine();
                        fm.addVehicle(new Bus(id, model, speed, 0.00,wheels));
                        System.out.println(model + " Bus " + id + " added");
                    }
                    else if (type.equalsIgnoreCase("Truck"))
                    {
                        System.out.print("Enter Num Wheels- ");
                        int wheels = sc.nextInt();
                        sc.nextLine();
                        fm.addVehicle(new Truck(id, model, speed, 0.00,wheels));
                        System.out.println(model + " Truck " + id + " added");
                    }
                    else if (type.equalsIgnoreCase("CargoShip"))
                    {
                        System.out.print("Does it have sail? Enter either true or false- ");
                        boolean sail = sc.nextBoolean();
                        sc.nextLine();
                        fm.addVehicle(new CargoShip(id, model, speed, 0.00,sail));
                        System.out.println(model + " CargoShip " + id + "added");
                    }
                    else if (type.equalsIgnoreCase("Airplane"))
                    {
                        System.out.print("Enter Max Altitude- ");
                        double alt = sc.nextDouble();
                        sc.nextLine();
                        fm.addVehicle(new Airplane(id, model, speed, 0.00,alt));
                        System.out.println(model + " Airplane " + id + " added");
                    }
                    else
                    {
                        System.out.println("Vehicle type not valid");
                    }
                }
                catch (Exception e)
                {
                    System.out.println("Error");
                    sc.nextLine();
                }
            }
            else if (choice == 2)
            {
                System.out.print("Enter vehicle ID to remove- ");
                String rid = sc.nextLine();
                try
                {
                    fm.removeVehicle(rid);
                    System.out.println("Vehicle " + rid + " removed");
                }
                catch (InvalidOperationException e)
                {
                    System.out.println("Error");
                }
            }
            else if (choice == 3)
            {
                System.out.print("Enter journey distance- ");
                try
                {
                    double dist = sc.nextDouble();
                    sc.nextLine();
                    fm.startAllJourneys(dist);

                    double totalFuel = fm.getTotalFuelConsumption(dist);
                    System.out.println("Total fuel consumed- " + totalFuel + " liters");
                }
                catch (Exception e)
                {
                    System.out.println("Distance input invalid");
                    sc.nextLine();
                }
            }
            else if (choice == 4)
            {
                System.out.print("Enter fuel amount- ");
                try
                {
                    double fuel = sc.nextDouble();
                    sc.nextLine();

                    if (fuel <= 0)
                    {
                        System.out.println("Fuel amount invalid");
                    }
                    else
                    {
                        List<Vehicle> fleet = fm.getFleet();
                        int count = 0;
                        int refueled = 0;
                        while (count < fleet.size())
                        {
                            Vehicle vehicle = fleet.get(count);
                            if (vehicle instanceof FuelConsumable)
                            {
                                try
                                {
                                    FuelConsumable fuelVehicle = (FuelConsumable) vehicle;
                                    fuelVehicle.refuel(fuel);
                                    System.out.println("Refueled " + vehicle.getId());
                                    refueled++;
                                }
                                catch (InvalidOperationException e)
                                {
                                    System.out.println("Error refueling " + vehicle.getId());
                                }
                            }
                            count++;
                        }
                        System.out.println("Refueled " + refueled + " vehicles successfully!");
                    }
                }
                catch (Exception e)
                {
                    System.out.println("Invalid fuel amount");
                    sc.nextLine();
                }
            }
            else if (choice == 5)
            {
                fm.maintainAll();
            }
            else if (choice == 6)
            {
                fm.generateReport();
            }
            else if (choice == 7)
            {
                System.out.print("Enter filename to save- ");
                String sfile = sc.nextLine();
                try
                {
                    fm.saveToFile(sfile);
                }
                catch (IOException e)
                {
                    System.out.println("Error saving file- ");
                }
            }
            else if (choice == 8)
            {
                System.out.print("Enter filename to load- ");
                String lfile = sc.nextLine();
                try
                {
                    fm.loadFromFile(lfile);
                }
                catch (IOException e)
                {
                    System.out.println("Error loading file- ");
                }
                catch (InvalidOperationException e)
                {
                    System.out.println("Error");
                }
            }
            else if (choice == 9)
            {
                System.out.print("Enter which type you want- ");
                System.out.print("Car");
                System.out.print("Truck");
                System.out.print("Bus");
                System.out.print("CargoShip");
                System.out.print("AirPlane");
                String stype = sc.nextLine();

                List<Vehicle> found = new ArrayList<>();

                if (stype.equals("Car"))
                {
                    found = fm.searchByType(Car.class);
                }
                else if (stype.equals("Bus"))
                {
                    found = fm.searchByType(Bus.class);
                }
                else if (stype.equals("Truck"))
                {
                    found = fm.searchByType(Truck.class);
                }
                else if (stype.equals("CargoShip"))
                {
                    found = fm.searchByType(CargoShip.class);
                }
                else if (stype.equals("Airplane"))
                {
                    found = fm.searchByType(Airplane.class);
                }
                else
                {
                    System.out.println("Vehicle type not in fleet");
                }

                if (found.size() > 0)
                {
                    System.out.println("Vehicles found- ");
                    int count = 0;
                    while (count<found.size())
                    {
                        Vehicle v = found.get(count);
                        v.displayInfo();
                        count++;
                    }
                }
                else
                {
                    System.out.println("No vehicles of that type in the fleet");
                }
            }
            else if (choice == 10)
            {
                List<Vehicle> maintenanceList = fm.getVehiclesNeedingMaintenance();

                if (maintenanceList.size()==0)
                {
                    System.out.println("No vehicles require maintainence");
                }
                else
                {
                    System.out.println("Vehicles needing maintenance- ");
                    int count = 0;
                    while (count<maintenanceList.size())
                    {
                        Vehicle vehicle = maintenanceList.get(count);
                        System.out.println((count + 1) + ". " + vehicle.getId() + " - " + vehicle.getClass().getSimpleName() + " (Mileage- " + vehicle.getCurrentMileage() + " km)");
                        count++;
                    }
                }
            }
            else if (choice == 11)
            {
                fm.sortMaxspeed();
                System.out.println("Fleet sorted by speed-");
                List<Vehicle> fleet=fm.getFleet();
                for (int i=0;i<fleet.size();i++)
                {
                    Vehicle v=fleet.get(i);
                    System.out.println((i+1)+") "+ v.getId()+","+v.getModel()+" has a max speed of- "+v.getMaxSpeed());
                }


            }
            else if (choice == 12)
            {
                fm.sortModelName();
                System.out.println("Fleet sorted by model-");
                List<Vehicle> fleet=fm.getFleet();
                for (int i=0;i<fleet.size();i++)
                {
                    Vehicle v=fleet.get(i);
                    System.out.println((i+1)+") "+ v.getModel()+" ("+v.getId()+" )");
                }
            }
            else if (choice == 13)
            {
                Vehicle v=fm.getFastestVehicle();
                if (v!=null)
                {
                    double maxspeed=v.getMaxSpeed();
                    List<Vehicle> fleet = fm.getFleet();
                    List<Vehicle> fastestVehicles = new ArrayList<>();
                    for (Vehicle veh: fleet)
                    {
                        if (veh.getMaxSpeed()==maxspeed)
                        {
                            fastestVehicles.add(veh);
                        }
                    }
                    if (fastestVehicles.size()==1)
                    {
                        System.out.println("The fastest vehicle is- ");
                        System.out.println(v.getId()+" "+v.getModel()+" and the speed is "+v.getMaxSpeed());
                    }
                    else
                    {
                        System.out.println("The vehicles are tied at fastest speed "+maxspeed+" are-");
                        for (int i=0;i<fastestVehicles.size();i++)
                        {
                            Vehicle x=fastestVehicles.get(i);
                            System.out.println(i+1+") "+x.getId());
                        }
                    }

                }
            }

            else if (choice == 14)
            {
                Vehicle v= fm.getSlowestVehicle();
                if (v!=null)
                {
                    double minspeed=v.getMaxSpeed();
                    List<Vehicle> fleet = fm.getFleet();
                    List<Vehicle> slowestVehicles = new ArrayList<>();
                    for (Vehicle veh:fleet)
                    {
                        if (veh.getMaxSpeed()==minspeed)
                        {
                            slowestVehicles.add(veh);
                        }
                    }
                    if (slowestVehicles.size()==1)
                    {
                        System.out.println("The slowest vehicle is- ");
                        System.out.println(v.getId()+" "+v.getModel()+" and the speed is "+v.getMaxSpeed());
                    }
                    else
                    {
                        System.out.println("The vehicles are tied at fastest speed "+minspeed+" are-");
                        for (int i=0;i<slowestVehicles.size();i++)
                        {
                            Vehicle x=slowestVehicles.get(i);
                            System.out.println(i+1+") "+x.getId());
                        }
                    }

                }
            }


            else if (choice == 15)
            {
                System.out.println("The unique models are-");
                fm.displayUniqueModels();

            }

            else if (choice == 16)
            {
                flag = false;
                System.out.println("Thank you");
            }


            else if (choice==17)
            {
                System.out.println("Enter Vehicle id of the vehicle you would like to add passengers to- ");
                String v_id= sc.nextLine();
                List<Vehicle> fleet=fm.getFleet();
                Vehicle targetVehicle = null;

                for (Vehicle v:fleet)
                {
                    if (v.getId().equals(v_id))
                    {
                        targetVehicle = v;
                        break;
                    }
                }
                if (targetVehicle==null)
                {
                    System.out.println("Vehicle with vehicle id "+v_id+" not found");
                }
                else if (!(targetVehicle instanceof PassengerCarrier))
                {
                    System.out.println(v_id+" vehicle cannot carry passengers");
                }
                else
                {
                    PassengerCarrier passengerVehicle =(PassengerCarrier)targetVehicle;
                    System.out.println("How many passengers would you like to add-");
                    int num_pass=sc.nextInt();
                    if (num_pass<=0)
                    {
                        System.out.println("Invalid input");
                    }
                    else
                    {
                        try
                        {
                            passengerVehicle.boardPassengers(num_pass);
                            System.out.println("Passengers succesfully added");

                        }
                        catch (OverloadException e)
                        {
                            throw new RuntimeException(e);
                        }
                        catch (InvalidOperationException e)
                        {
                            throw new RuntimeException(e);
                        }
                    }
                }

            }



            else if (choice==18)
            {
                System.out.println("Enter Vehicle id of the vehicle you would like to disembark passengers from- ");
                String v_id= sc.nextLine();
                List<Vehicle> fleet=fm.getFleet();
                Vehicle targetVehicle = null;

                for (Vehicle v:fleet)
                {
                    if (v.getId().equals(v_id))
                    {
                        targetVehicle = v;
                        break;
                    }
                }
                if (targetVehicle==null)
                {
                    System.out.println("Vehicle with vehicle id "+v_id+" not found");
                }
                else if (!(targetVehicle instanceof PassengerCarrier))
                {
                    System.out.println(v_id+" vehicle cannot carry passengers");
                }
                else
                {
                    PassengerCarrier passengerVehicle =(PassengerCarrier)targetVehicle;
                    System.out.println("How many passengers would you like to disembark-");
                    int num_pass=sc.nextInt();
                    if (num_pass<=0)
                    {
                        System.out.println("Invalid input");
                    }
                    else
                    {
                        try
                        {
                            passengerVehicle.disembarkPassengers(num_pass);
                            System.out.println("Passengers succesfully disembarked");

                        }
                        catch (InvalidOperationException e)
                        {
                            throw new RuntimeException(e);
                        }
                    }
                }

            }


            else if (choice==19)
            {
                System.out.println("Enter Vehicle id of the vehicle you would like to load cargo to- ");
                String v_id= sc.nextLine();
                List<Vehicle> fleet=fm.getFleet();
                Vehicle targetVehicle = null;

                for (Vehicle v:fleet)
                {
                    if (v.getId().equals(v_id))
                    {
                        targetVehicle = v;
                        break;
                    }
                }
                if (targetVehicle==null)
                {
                    System.out.println("Vehicle with vehicle id "+v_id+" not found");
                }
                else if (!(targetVehicle instanceof CargoCarrier))
                {
                    System.out.println(v_id+" vehicle cannot carry cargo");
                }
                else
                {
                    CargoCarrier cargoVehicle =(CargoCarrier)targetVehicle;
                    System.out.println("How much cargo would you like to load (kg)-");
                    double cargo_weight=sc.nextDouble();
                    if (cargo_weight<=0)
                    {
                        System.out.println("Invalid input");
                    }
                    else
                    {
                        try
                        {
                            cargoVehicle.loadCargo(cargo_weight);
                            System.out.println("Cargo succesfully loaded");

                        }
                        catch (OverloadException e)
                        {
                            throw new RuntimeException(e);
                        }
                        catch (InvalidOperationException e)
                        {
                            throw new RuntimeException(e);
                        }
                    }
                }

            }


            else if (choice==20)
            {
                System.out.println("Enter Vehicle id of the vehicle you would like to unload cargo from- ");
                String v_id= sc.nextLine();
                List<Vehicle> fleet=fm.getFleet();
                Vehicle targetVehicle = null;

                for (Vehicle v:fleet)
                {
                    if (v.getId().equals(v_id))
                    {
                        targetVehicle = v;
                        break;
                    }
                }
                if (targetVehicle==null)
                {
                    System.out.println("Vehicle with vehicle id "+v_id+" not found");
                }
                else if (!(targetVehicle instanceof CargoCarrier))
                {
                    System.out.println(v_id+" vehicle cannot carry cargo");
                }
                else
                {
                    CargoCarrier cargoVehicle =(CargoCarrier)targetVehicle;
                    System.out.println("How much cargo would you like to unload (kg)-");
                    double cargo_weight=sc.nextDouble();
                    if (cargo_weight<=0)
                    {
                        System.out.println("Invalid input");
                    }
                    else
                    {
                        try
                        {
                            cargoVehicle.unloadCargo(cargo_weight);
                            System.out.println("Cargo succesfully unloaded");

                        }
                        catch (InvalidOperationException e)
                        {
                            throw new RuntimeException(e);
                        }
                    }
                }

            }


            else if (choice==21)
            {
                fm.sortEfficiency();
                List<Vehicle> fleet=fm.getFleet();
                System.out.println("More kilometers per litre is better fuel efficiency");
                System.out.println("Fleet sorted by fuel efficiency-");
                for (int i=0;i<fleet.size();i++)
                {
                    Vehicle v=fleet.get(i);
                    System.out.println((i+1)+") "+ v.getId()+","+v.getModel()+" has a fuel efficiency of"+v.calculateFuelEfficiency());
                }


            }


            else if (choice == 22)
            {
                if (fm.getFleetSize() < 3)
                {
                    System.out.println("You need at least 3 vehicles to start the simulator!");
                }
                else
                {

                    // Launch GUI without asking about sync
                    SwingUtilities.invokeLater(()-> {

                            try
                            {
                                FleetSimulatorGUI gui = new FleetSimulatorGUI(fm);
                            }
                            catch (Exception e)
                            {
                                System.out.println("ERROR creating GUI!");
                            }

                    });
                }
            }

            else
            {
                System.out.println("Invalid input");
            }

        }
        sc.close();
    }
}
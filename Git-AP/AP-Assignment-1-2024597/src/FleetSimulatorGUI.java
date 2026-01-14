
import Vehicles.*;
import Interfaces.*;
import Exceptions.*;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import Management.FleetManager;


public class FleetSimulatorGUI extends JFrame
{

    private FleetManager fleetManager;

    // Vehicle threads
    private List<VehicleThread> vehicleThreads;


    // GUI Components
    private JButton startButton;
    private JButton pauseButton;
    private JButton resumeButton;
    private JButton stopButton;
    private JCheckBox syncCheckBox;

    private JPanel vehiclePanel;
    private JLabel totalDistanceLabel;

    // Vehicle display components
    private List<JLabel> vehicleLabels;
    private List<JButton> refuelButtons;


    public FleetSimulatorGUI(FleetManager fm)
    {

        this.fleetManager = fm;


        setTitle("Fleet GUI - Assignment 3");
        setSize(700, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));


        vehicleThreads = new ArrayList<>();
        vehicleLabels = new ArrayList<>();
        refuelButtons = new ArrayList<>();


        createControlPanel();//creating control panel
        createVehiclePanel();//vehicle panels
        createTotalPanel();//total stats
        loadVehiclesFromFleetManager();//loading vehicles

        setVisible(true);

        setLocationRelativeTo(null); // Center of screen
        toFront();
        requestFocus();

    }



    private void createControlPanel()
    {


        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(new FlowLayout());
        controlPanel.setBorder(BorderFactory.createTitledBorder("Simulation Controls"));

        startButton = new JButton("START");
        pauseButton = new JButton("PAUSE");
        resumeButton = new JButton("RESUME");
        stopButton = new JButton("STOP");

        //cant use them at start
        pauseButton.setEnabled(false);
        resumeButton.setEnabled(false);
        stopButton.setEnabled(false);

        // Button actions
        startButton.addActionListener(event-> startSimulation());
        pauseButton.addActionListener(event-> pauseSimulation());
        resumeButton.addActionListener(event -> resumeSimulation());
        stopButton.addActionListener(event -> stopSimulation());

        syncCheckBox = new JCheckBox("Enable Synchronization", false);
        syncCheckBox.setFont(new Font("Arial", Font.BOLD, 13));
        syncCheckBox.addActionListener(e -> toggleSynchronization());

        // Add buttons
        controlPanel.add(startButton);
        controlPanel.add(pauseButton);
        controlPanel.add(resumeButton);
        controlPanel.add(stopButton);
        controlPanel.add(new JLabel("  |  ")); // Separator
        controlPanel.add(syncCheckBox); // ADD THIS

        add(controlPanel,BorderLayout.NORTH);
    }

    private void toggleSynchronization()
    {
        VehicleThread.sync = syncCheckBox.isSelected();
    }

    private void createVehiclePanel()
    {
        vehiclePanel = new JPanel();
        vehiclePanel.setLayout(new BoxLayout(vehiclePanel, BoxLayout.Y_AXIS));
        vehiclePanel.setBorder(BorderFactory.createTitledBorder("Vehicles on Highway"));

        JScrollPane scrollPane = new JScrollPane(vehiclePanel);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void createTotalPanel()
    {
        JPanel totalPanel = new JPanel();
        totalPanel.setBorder(BorderFactory.createTitledBorder("Total Highway Statistics"));
        totalPanel.setPreferredSize(new Dimension(700, 80));

        totalDistanceLabel = new JLabel("TOTAL HIGHWAY DISTANCE: 0 km");
        totalDistanceLabel.setFont(new Font("Arial", Font.BOLD, 18));
        totalDistanceLabel.setForeground(Color.BLACK);

        totalPanel.add(totalDistanceLabel);
        add(totalPanel, BorderLayout.SOUTH);
    }


    //loading the vehicles from our fleet manager
    private void loadVehiclesFromFleetManager()
    {
        List<Vehicle> fleet = fleetManager.getFleet();

        for (Vehicle vehicle : fleet)
        {

            if (vehicle instanceof FuelConsumable)
            {
                FuelConsumable fuelVehicle = (FuelConsumable) vehicle;

                // If no fuel, add some fuel automatically for simulation
                if (fuelVehicle.getFuelLevel() < 1.0)
                {
                    try
                    {
                        System.out.println("All vehicles in a highway have some fuel atleast, we can refuel them if needed");
                        fuelVehicle.refuel(1.0);
                    }
                    catch (InvalidOperationException e)
                    {
                        throw new RuntimeException(e);
                    }

                }
            }

            //creating a thread for vehicle
            VehicleThread vThread = new VehicleThread(vehicle, this);
            vehicleThreads.add(vThread);
            addVehicleDisplay(vThread);

        }

    }

    private void addVehicleDisplay(VehicleThread vThread)
    {
        Vehicle vehicle = vThread.getVehicle();

        // Create panel for this vehicle
        JPanel vPanel = new JPanel();
        vPanel.setLayout(new BorderLayout(5, 5));
        vPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
        vPanel.setPreferredSize(new Dimension(650, 100));
        vPanel.setMaximumSize(new Dimension(650, 100));

        // Vehicle info label
        JLabel infoLabel = new JLabel(getVehicleInfo(vehicle));
        infoLabel.setFont(new Font("Monospaced", Font.PLAIN, 12));
        vehicleLabels.add(infoLabel);

        // Refuel button
        JButton refuelBtn = new JButton("REFUEL");
        refuelBtn.addActionListener(e -> refuelVehicle(vehicle));
        refuelButtons.add(refuelBtn);

        vPanel.add(infoLabel, BorderLayout.CENTER);
        vPanel.add(refuelBtn, BorderLayout.EAST);

        vehiclePanel.add(vPanel);
        vehiclePanel.add(Box.createRigidArea(new Dimension(0, 10)));
    }

    private String getVehicleInfo(Vehicle vehicle)
    {
        String status = "STOPPED";
        String fuelLevel = "0.0";
        String vehicleType = vehicle.getClass().getSimpleName();

        if (vehicle instanceof FuelConsumable)
        {
            FuelConsumable fuelVehicle = (FuelConsumable) vehicle;
            fuelLevel = String.format("%.1f", fuelVehicle.getFuelLevel());

            if (fuelVehicle.getFuelLevel() > 0.1)
            {
                for (VehicleThread vt : vehicleThreads)
                {
                    if (vt.getVehicle() == vehicle)
                    {
                        if (vt.isRunning() && !vt.isPaused())
                        {
                            status = "RUNNING";
                        }
                        else if (vt.isPaused())
                        {
                            status = "PAUSED";
                        }
                        break;
                    }
                }
            }
            else
            {
                status = "OUT OF FUEL";
            }
        }

        return "<html><b>[" + vehicleType + "] " + vehicle.getId() + "</b> (" + vehicle.getModel() + ")<br>" +
                "Mileage: " + vehicle.getCurrentMileage() + " km | Fuel: " + fuelLevel + " L | Max Speed: " + vehicle.getMaxSpeed() + " km/h | Status: <b>" + status + "</b></html>";
    }

    public void updateDisplay() //called by vehicle threads
    {
        SwingUtilities.invokeLater(() ->
        {
            // Update each vehicle display
            for (int i = 0; i < vehicleThreads.size(); i++)
            {
                Vehicle vehicle = vehicleThreads.get(i).getVehicle();
                vehicleLabels.get(i).setText(getVehicleInfo(vehicle));
            }

            // Update total distance
            totalDistanceLabel.setText("TOTAL HIGHWAY DISTANCE: " + VehicleThread.highwayDistance + " km"
            );
        });
    }

    private void startSimulation()
    {
        // Reset highway distance counter
        VehicleThread.highwayDistance = 0;

        // Start all vehicle threads
        for (VehicleThread vThread : vehicleThreads)
        {
            if (!vThread.isAlive())
            {
                vThread.start();
            }
        }

        // Update button states
        startButton.setEnabled(false);
        pauseButton.setEnabled(true);
        resumeButton.setEnabled(false);
        stopButton.setEnabled(true);
        syncCheckBox.setEnabled(false);

    }

    private void pauseSimulation()
    {
        // Pause all vehicle threads
        for (VehicleThread vThread : vehicleThreads)
        {
            vThread.pauseVehicle();
        }

        // Update button states
        pauseButton.setEnabled(false);
        resumeButton.setEnabled(true);

        updateDisplay();
    }

    private void resumeSimulation()
    {
        for (VehicleThread vThread : vehicleThreads)
        {
            vThread.resumeVehicle();
        }

        pauseButton.setEnabled(true);
        resumeButton.setEnabled(false);

        updateDisplay();
    }

    private void stopSimulation()
    {
        // Stop all vehicle threads
        for (VehicleThread vThread : vehicleThreads)
        {
            vThread.stopVehicle();
        }

        // Update button states
        startButton.setEnabled(false);
        pauseButton.setEnabled(false);
        resumeButton.setEnabled(false);
        stopButton.setEnabled(false);

        syncCheckBox.setEnabled(true);
        updateDisplay();

    }

    private void refuelVehicle(Vehicle vehicle)
    {
        if (vehicle instanceof FuelConsumable)
        {
            try
            {
                FuelConsumable fuelVehicle = (FuelConsumable) vehicle;
                fuelVehicle.refuel(10.0);// random valie we took
                updateDisplay();

                JOptionPane.showMessageDialog(this, vehicle.getId() + " refueled with 10 litres");
            }
            catch (InvalidOperationException e)//error handling
            {
                JOptionPane.showMessageDialog(this, "Error refueling: " + e.getMessage());
            }
        }
    }
}



















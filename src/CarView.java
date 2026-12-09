import java.awt.*;
import javax.swing.*;

public class CarView extends JFrame {
    public static final int X = 800;
    public static final int Y = 800;

    private CarController carC;
    private final DrawPanel drawPanel;

    private final JPanel controlPanel = new JPanel();
    private final JPanel gasPanel = new JPanel();

    private  JSpinner gasSpinner;
    private int gasAmount = 50;
    private final JLabel gasLabel = new JLabel("Amount of gas");

    private final JButton gasButton = new JButton("Gas");
    private final JButton brakeButton = new JButton("Brake");
    private final JButton leftButton = new JButton("← Turn left ←");
    private final JButton rightButton = new JButton("→ Turn right →");
    private final JButton turboOnButton = new JButton("Saab Turbo on");
    private final JButton turboOffButton = new JButton("Saab Turbo off");
    
    private final JButton addCarButton = new JButton("Add car");
    private final JButton removeCarButton = new JButton("Remove car");
    
    private final JButton startButton = new JButton("Start all cars");
    private final JButton stopButton = new JButton("Stop all cars");

    public CarView(String framename, CarModel model) {
        this.drawPanel = new DrawPanel(X, Y - 240, model);
        initComponents(framename);
    }

    public void setController(CarController controller) {
        this.carC = controller;
    }

    private void initComponents(String title) {
        this.setTitle(title);
        this.setPreferredSize(new Dimension(X, Y));
        this.setLayout(new FlowLayout(FlowLayout.LEFT, 0, 0));

        this.add(drawPanel);

        SpinnerModel spinnerModel = new SpinnerNumberModel(
            gasAmount,
            0,
            100,
            1
        );

        gasSpinner = new JSpinner(spinnerModel);

        gasSpinner.addChangeListener(e -> {
            gasAmount = (int) ((JSpinner) e.getSource()).getValue();
        });

        gasPanel.setLayout(new BorderLayout());
        gasPanel.add(gasLabel, BorderLayout.PAGE_START);
        gasPanel.add(gasSpinner, BorderLayout.PAGE_END);

        this.add(gasPanel);

        controlPanel.setLayout(new GridLayout(2, 4));

        controlPanel.add(gasButton, 0);
        controlPanel.add(turboOnButton, 1);
        controlPanel.add(brakeButton, 2);
        controlPanel.add(turboOffButton, 3);
        controlPanel.add(leftButton, 4);
        controlPanel.add(rightButton, 5);

        controlPanel.setPreferredSize(new Dimension((X / 2) + 4, 200));
        this.add(controlPanel);
        controlPanel.setBackground(Color.CYAN);

        startButton.setBackground(Color.BLUE);
        startButton.setForeground(Color.GREEN);
        startButton.setPreferredSize(new Dimension(X / 5 - 15, 200));
        this.add(startButton);

        stopButton.setBackground(Color.RED);
        stopButton.setForeground(Color.BLACK);
        stopButton.setPreferredSize(new Dimension(X / 5 - 15, 200));
        this.add(stopButton);
        JPanel carManagementPanel = new JPanel(new GridLayout(1, 2));

        carManagementPanel.add(addCarButton);
        carManagementPanel.add(removeCarButton);
        this.add(carManagementPanel);

        gasButton.addActionListener(e -> carC.gas(gasAmount));
        brakeButton.addActionListener(e -> carC.brake(gasAmount));

        leftButton.addActionListener(e -> carC.turnLeft());
        rightButton.addActionListener(e -> carC.turnRight());

        turboOnButton.addActionListener(e -> carC.setSaabTurboOn());
        turboOffButton.addActionListener(e -> carC.setSaabTurboOff());

        startButton.addActionListener(e -> carC.startAllCars());
        stopButton.addActionListener(e -> carC.stopAllCars());
        
        addCarButton.addActionListener(e -> carC.addCar());
        removeCarButton.addActionListener(e -> carC.removeCar());
        
        this.pack();

        Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
        this.setLocation(
            dim.width / 2 - this.getSize().width / 2,
            dim.height / 2 - this.getSize().height / 2
        );

        this.setVisible(true);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
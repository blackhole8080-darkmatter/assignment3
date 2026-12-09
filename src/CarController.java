import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class CarController {
    private final int delay = 50;
    private final Timer timer;
    private final CarModel model;
    private final CarView view;

    public CarController(CarModel model, CarView view) {
        this.model = model;
        this.view = view;

        timer = new Timer(delay, new TimerListener());
    }

    public void startTimer() {
        timer.start();
    }

    private class TimerListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            model.update();
            
        }
    }

    public void gas(int amount) {
        model.gas(amount / 100.0);
    }

    public void brake(int amount) {
        model.brake(amount / 100.0);
    }

    public void startAllCars() {
        model.startAllCars();
    }

    public void stopAllCars() {
        model.stopAllCars();
    }

    public void turnLeft() {
        model.turnLeft();
    }

    public void turnRight() {
        model.turnRight();
    }

    public void setSaabTurboOn() {
        model.setTurboOn();
    }

    public void setSaabTurboOff() {
        model.setTurboOff();
    }
    
    public void addCar() {
     if (model.getCars().size() >= 10) {
        return;
     }

     if (model.getCars().size() % 2 == 0) {
        model.addCar(CarFactory.createVolvo240());
     } else {
        model.addCar(CarFactory.createSaab95());
     }
    }

    public void removeCar() {
     model.removeCar();
    }
}

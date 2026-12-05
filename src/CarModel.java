import java.util.ArrayList;

public class CarModel {
    private final ArrayList<Car> cars;
    private final int width;
    private final int height;

    public CarModel(int width, int height) {
        this.cars = new ArrayList<>();
        this.width = width;
        this.height = height;
    }

    public void addCar(Car car) {
        cars.add(car);
    }

    public void update() {
        for (Car car : cars) {
            car.move();
            car.checkBounds(width, height);
        }
    }

    public void gas(double amount) {
        for (Car car : cars) {
            car.gas(amount);
        }
    }

    public void brake(double amount) {
        for (Car car : cars) {
            car.brake(amount);
        }
    }

    public void startAllCars() {
        for (Car car : cars) {
            car.startEngine();
        }
    }

    public void stopAllCars() {
        for (Car car : cars) {
            car.stopEngine();
        }
    }

    public void turnLeft() {
        for (Car car : cars) {
            car.turnLeft();
        }
    }

    public void turnRight() {
        for (Car car : cars) {
            car.turnRight();
        }
    }

    public void setTurboOn() {
        for (Car car : cars) {
            if (car instanceof Saab95 saab95) {
                saab95.setTurboOn();
            }
        }
    }

    public void setTurboOff() {
        for (Car car : cars) {
            if (car instanceof Saab95 saab95) {
                saab95.setTurboOff();
            }
        }
    }

    public ArrayList<Car> getCars() {
    return cars;
    }
}
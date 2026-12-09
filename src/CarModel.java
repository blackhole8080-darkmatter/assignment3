import java.util.ArrayList;
import java.util.List;
public class CarModel {
    private final ArrayList<Car> cars;
    private final List<CarListener> listeners = new ArrayList<>();
    private final int width;
    private final int height;
    private static final int MAX_CARS = 10;

    public CarModel(int width, int height) {
        this.cars = new ArrayList<>();
        this.width = width;
        this.height = height;
    }
    public void addListener(CarListener listener) {
        listeners.add(listener);
      }

    private void notifyListeners() {
        for (CarListener listener : listeners) {
            listener.onModelChanged();
          }
      }
    public void addCar(Car car) {
     if (cars.size() >= MAX_CARS) {
        return;
     }

     cars.add(car);
     notifyListeners();
    }
    public void update() {
        for (Car car : cars) {
            car.move();
            car.checkBounds(width, height);
        }
        notifyListeners();
    }

    public void gas(double amount) {
        for (Car car : cars) {
            car.gas(amount);
        }
        notifyListeners();
    }

    public void brake(double amount) {
        for (Car car : cars) {
            car.brake(amount);
        }
        notifyListeners();
    }

    public void startAllCars() {
        for (Car car : cars) {
            car.startEngine();
        }
        notifyListeners();
    }

    public void stopAllCars() {
        for (Car car : cars) {
            car.stopEngine();
        }
        notifyListeners();
    }

    public void turnLeft() {
        for (Car car : cars) {
            car.turnLeft();
        }
        notifyListeners();
    }

    public void turnRight() {
        for (Car car : cars) {
            car.turnRight();
        }
        notifyListeners();
    }

    public void setTurboOn() {
        for (Car car : cars) {
            if (car instanceof Saab95 saab95) {
                saab95.setTurboOn();
            }
        }
        notifyListeners();
    }

    public void setTurboOff() {
        for (Car car : cars) {
            if (car instanceof Saab95 saab95) {
                saab95.setTurboOff();
            }
        }
        notifyListeners();
    }

    public void removeCar() {
     if (cars.isEmpty()) {
        return;
     }

     cars.remove(cars.size() - 1);
     notifyListeners();
    }

    public ArrayList<Car> getCars() {
    return cars;
    }
}

public class CarApplication {
    public static void main(String[] args) {
        CarModel model = new CarModel(800, 560);

        Car volvo = CarFactory.createVolvo240();
        Car saab = CarFactory.createSaab95();

        volvo.setX(0);
        volvo.setY(0);

        saab.setX(0);
        saab.setY(100);

        model.addCar(volvo);
        model.addCar(saab);

        CarView view = new CarView("CarSim 1.0", model);
        CarController controller = new CarController(model, view);

        view.setController(controller);

        controller.startTimer();
    }
}

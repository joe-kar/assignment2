import java.util.ArrayList;

class CarFactory {
    private ArrayList<Car> cars;

    public CarFactory(ArrayList<Car> cars) {
        this.cars = cars;
    }

    public void createCar(String cartype) {
        if (cars.size() < 10) {
            switch (cartype) {
                case "Volvo240":
                    cars.add(new Volvo240());
                    break;
                case "Saab95":
                    cars.add(new Saab95());
                    break;
                default:
                    throw new IllegalArgumentException("Unknown car type");
            }
        }
    }

    public void destroyCar() {
        cars.remove(cars.size() - 1);
    }
}
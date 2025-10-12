import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.stream.Collectors;

public class CarDealership {
    private List<Car> cars = new ArrayList<>();

    public boolean addCar(Car car){
        boolean checkVIN = cars.stream().anyMatch(x -> x.getVIN().equals(car.getVIN()));
        if(checkVIN){
            System.out.println("Машина с таким VIN уже существует");
            return false;
        }
        else{
            cars.add(car);
        }
        return true;
    }
    public List<Car> findByManufacturer(String manufacturer){
        if (cars.isEmpty()) {
            System.out.println("Нет машин в автопарке");
            return null; 
        }
        return cars.stream().filter(x -> x.getManufacturer().equals(manufacturer)).toList();
    }
    
    public boolean avgPriceType(CarType type){
        OptionalDouble per = cars.stream().filter(x -> x.getType() == type).mapToDouble(Car::getPrice).average();
        // Использую OptionalDouble для случиев если в машину не была вписана цена т.к. он напрямую сообщает есть ли что-то в контейнере
        // или нет.
        if(per.isPresent()){
            System.out.println(per.getAsDouble());
            return true;
        }
        else if(cars.isEmpty()){
            System.out.println("Нет машин в автопарке");
        }
        return false;
    }
    public List<Car> getSortYearCar(){
        if (cars.isEmpty()) {
            System.out.println("Нет машин в автопарке");
            return null; 
        }
        return cars.stream().sorted().toList();
    }
    public Map<CarType, Long> getTypeCarStatistic() {
        if (cars.isEmpty()) {
            System.out.println("Нет машин в автопарке");
            return null; 
        } 
        return cars.stream()
                .collect(Collectors.groupingBy(Car::getType, Collectors.counting()));
    }
    public Optional<Car> getNewCar() {
        if (cars.isEmpty()) {
            System.out.println("Нет машин в автопарке");
            return null; 
        }

        Car newCar = cars.get(0);
        for (Car car : cars) {
            if (car.getYear() > newCar.getYear()) {
                newCar = car;
            }
        }
        return Optional.of(newCar);
    }

    public Optional<Car> getOldCar() {
        if (cars.isEmpty()) {
            System.out.println("Нет машин в автопарке");
            return null; 
        }

        Car oldCar = cars.get(0);
        for (Car car : cars) {
            if (car.getYear() < oldCar.getYear()) {
                oldCar = car;
            }
        }
        return Optional.of(oldCar);
    }
}

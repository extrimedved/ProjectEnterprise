import java.util.Objects;

enum CarType {
    SEDAN, SUV, ELECTRIC, HATCHBACK, CROSSOVER
}

public class Car implements Comparable<Car>{
    private String vin;
    private String model;
    private String manufacturer;
    private int year;
    private int mileage;
    private double price;
    private CarType type;

    public Car(String vin, String model, String manufacturer, int year, int mileage, double price, CarType type) {
        this.vin = vin;
        this.model = model;
        this.manufacturer = manufacturer;
        this.year = year;
        this.mileage = mileage;
        this.price = price;
        this.type = type;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }
        Car car = (Car) obj;
        return Objects.equals(vin, car.vin);
    }
    @Override
    public int hashCode() {
        return Objects.hash(vin);
    }
    @Override
    public String toString() {
        return "Машина{" +
                "vin=" + vin + 
                ", модель=" + model + 
                ", производитель=" + manufacturer +
                ", год производства =" + year +
                ", пробег=" + mileage +
                ", цена=" + price +
                ", тип машины=" + type +
                '}';
    }
    @Override
    public int compareTo(Car other) {
        return Integer.compare(other.year, this.year);
    }

    public String getVIN(){
        return vin;
    }
    public Integer getMileage(){
        return mileage;
    }
    public Double getPrice(){
        return price;
    }
    public String getManufacturer(){
        return manufacturer;
    }
    public CarType getType(){
        return type;
    }
    public int getYear(){
        return year;
    }
}

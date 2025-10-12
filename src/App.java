import java.util.*;
import java.util.stream.Collectors;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        int[] carYears = new int[50];
        for (int i = 0; i < carYears.length; i++) {
            carYears[i] = 2000 + random.nextInt(26); 
        }

        System.out.println("Машины после 2015 года:");
        Arrays.stream(carYears).filter(x -> x > 2015).forEach(x -> System.out.println(x + " "));
        int sum = Arrays.stream(carYears).sum();
        System.out.println("Средний возраст авто:" + " " + sum/carYears.length);

        System.out.println("Отсортированный список машин:");
        List<String> list = List.of("Toyota Camry", "BMW X5", "Tesla", "BMW X5");
        var listSort = list.stream().distinct().sorted(Comparator.reverseOrder()).toList();
        listSort.stream().forEach(x -> System.out.println(x + " "));

        System.out.println("Добавляем машины в Set и заменяем Tesla на ELECTRO_CAR:");
        Set<String> car = new HashSet<String>(); 

        car = list.stream().map(m -> m.contains("Tesla") ? "ELECTRO_CAR" : m).collect(Collectors.toSet());
        car.stream().forEach(x -> System.out.println(x + " "));

        System.out.println("Мышины дубликаты по vin:");
        Set<Car> cars = new HashSet<Car>();

        cars.add(new Car("JHMCM56557C404453", "Camry", "Toyota", 2018, 100000, 500000, CarType.SEDAN));
        cars.add(new Car("Y6D1103078XXXXXXX", "X5", "BMW", 2020, 80000, 3000000, CarType.CROSSOVER));
        cars.add(new Car("JHMCM56557C404453", "Camry", "Toyota", 2015, 80000, 450000, CarType.ELECTRIC));
        cars.forEach(x -> System.out.println(x + " "));
        System.out.println("Дублирующиеся vin не добавляются");
        System.out.println("Сортируем по году выпуска");
        cars.stream().sorted().forEach(x -> System.out.println(x + " "));

        System.out.println("Все машины нового списка:");
        List<Car> carInList = new ArrayList<Car>();
        carInList.add(new Car("sdgsdgsd", "Logan", "Renoult", 2003, 50000, 232423, CarType.SEDAN));
        carInList.add(new Car("trhewrew", "Granta", "Lada", 2004, 30000, 12213, CarType.CROSSOVER));
        carInList.add(new Car("reqgqwef", "Camry", "Tayota", 2005, 20000, 54545, CarType.ELECTRIC));
        carInList.add(new Car("yjytetres", "Dustes", "Renoult", 2006, 100000, 13215, CarType.HATCHBACK));
        carInList.add(new Car("hwtgwr", "Vesta", "Lada", 2007, 34000, 4363663, CarType.SUV));
        
        carInList.forEach(x -> System.out.println(x + " "));
        System.out.println("Машины с пробегом < 50 000 км:");
        carInList.stream().filter(c -> c.getMileage() < 50000).forEach(x -> System.out.println(x + " "));
        System.out.println("Машины отсортированные по цене (по убыванию):");
        var resultCarInList = carInList.stream().sorted(Comparator.comparingDouble(Car::getPrice).reversed()).toList();
        resultCarInList.stream().forEach(x -> System.out.println(x + " "));
        
        System.out.println("Топ-3 самые дорогие машины:");
        resultCarInList.stream().limit(3).forEach(x -> System.out.println(x + " "));

        double avgMillages = carInList.stream()
                        .mapToInt(Car::getMileage)
                        .average()
                        .orElse(0);
        System.out.println("Cредний пробег всех машин: " + avgMillages);

        System.out.println("\nГруппировка по производителю:");

        Map<String, List<Car>> grouped = carInList.stream()
                .collect(Collectors.groupingBy(Car::getManufacturer));
        grouped.forEach((manufacturer, listsCar) -> {
            System.out.println(manufacturer + ": " + listsCar);
        });
        
        CarDealership carDealership = new CarDealership();
        while (true) {
            System.out.println("Меню автоцентра:");
            
            System.out.println("1. Добавить машину");
            System.out.println("2. Найти все машины указанного производителя");
            System.out.println("3. Вывести среднюю цену машин определённого типа");
            System.out.println("4. Вернуть список машин, отсортированных по году выпуска");
            System.out.println("5. Количество машин каждого типа");
            System.out.println("6. Самая новая машина в наличии");
            System.out.println("7. Самая старая машина в наличии");
            System.out.println("0. Выйти");
            System.out.print("Выбор: ");

            int per = sc.nextInt();
            sc.nextLine();
            switch (per) {
                case 1: 
                    System.out.print("VIN: ");
                    String vin = sc.nextLine();
                    System.out.print("Производитель: ");
                    String manufacturer = sc.nextLine();
                    System.out.print("Модель: ");
                    String model = sc.nextLine();
                    System.out.print("Год: ");
                    int year = sc.nextInt();
                    System.out.print("Пробег: ");
                    int mileage = sc.nextInt();
                    System.out.print("Цена: ");
                    double price = sc.nextDouble();

                    System.out.println("Выберите тип автомабиля: ");
                    System.out.println("1. SEDAN");
                    System.out.println("2. SUV");
                    System.out.println("3. ELECTRIC");
                    System.out.println("4. HATCHBACK");
                    System.out.println("5. CROSSOVER");

                    int carType = sc.nextInt();
                    CarType type;
                    
                    switch (carType) {
                        case 1:
                            type = CarType.SEDAN;
                            break;
                        case 2:
                            type = CarType.SUV;
                            break;
                        case 3:
                            type = CarType.ELECTRIC;
                            break;
                        case 4:
                            type = CarType.HATCHBACK;
                            break;
                        case 5:
                            type = CarType.CROSSOVER;
                            break;
                    
                        default:
                            System.out.println("Вы не выбрали тип. По умолчанию ставим Sedan ");
                            type = CarType.SEDAN;
                            break;
                    }
                    
                    boolean res = carDealership.addCar(new Car(vin, model, manufacturer, year, mileage, price, type));
                    if(res){
                        System.out.println("Машина успешно добавлена");
                    }
                    break;
                

                case 2: 
                    System.out.print("Введите производителя: ");
                    String manufacturers = sc.nextLine();
                    var resultFindByManufacturer = carDealership.findByManufacturer(manufacturers);
                    if(resultFindByManufacturer != null){
                        resultFindByManufacturer.forEach(x -> System.out.println(x + " "));
                    }
                    break;
                

                case 3: 
                    System.out.println("Выберите тип: ");
                    System.out.println("1. SEDAN");
                    System.out.println("2. SUV");
                    System.out.println("3. ELECTRIC");
                    System.out.println("4. HATCHBACK");
                    System.out.println("5. CROSSOVER");
                    int carType2 = sc.nextInt();
                    CarType type2;
                    switch (carType2) {
                        case 1:
                            type2 = CarType.SEDAN;
                            break;
                        case 2:
                            type2 = CarType.SUV;
                            break;
                        case 3:
                            type2 = CarType.ELECTRIC;
                            break;
                        case 4:
                            type2 = CarType.HATCHBACK;
                            break;
                        case 5:
                            type2 = CarType.CROSSOVER;
                            break;
                    
                        default:
                            System.out.println("Вы не выбрали тип. По умолчанию ставим Sedan ");
                            type2 = CarType.SEDAN;
                            break;
                    }
                    carDealership.avgPriceType(type2);
                    break;
                

                case 4: 
                    var resultGetSortYearCar = carDealership.getSortYearCar();
                    if(resultGetSortYearCar != null){
                        resultGetSortYearCar.forEach(x -> System.out.println(x + " "));
                    }
                    break;

                case 5: 
                    var resultGetTypeCarStatistic = carDealership.getTypeCarStatistic();
                    if(resultGetTypeCarStatistic != null){
                        System.out.println(resultGetTypeCarStatistic);
                    }
                    
                    break;

                case 6: 
                    var resultgetNewCar = carDealership.getNewCar();
                    if(resultgetNewCar != null){
                        resultgetNewCar.ifPresent(c -> System.out.println("Новая машина: " + c));
                    }
                    break;
                
                case 7:
                var resultgetOldCar = carDealership.getOldCar();
                    if(resultgetOldCar != null){
                        resultgetOldCar.ifPresent(c -> System.out.println("Старая машина: " + c));
                    }
                    break;

                case 0:  
                    System.out.println("Программа завершена");
                    return;

                default: 
                    System.out.println("Неверный выбор!");
            }
        }
    }
}

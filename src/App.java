import java.util.function.*;

public class App {
    public static void main(String[] args){
        Printable p = () -> System.out.println("Выводим с помощью лямда-вырожений данное сообщение");
        p.print();

        Predicate<String> examinationNull = s -> s != null;
        Predicate<String> examinationEmpty = s -> !s.isEmpty(); 
        Predicate<String> examinationNullAndEmpty = examinationNull.and(examinationEmpty); 

        System.out.println("Проводим проверку на null: " + examinationNull.test(null));
        System.out.println("Проводим проверку на Empty: " + examinationEmpty.test(""));
        System.out.println("Проводим проверку на Empty и null: " + examinationNullAndEmpty.test(null) + " " + examinationNullAndEmpty.test(""));

        Predicate<String> firstWordJOrN = s -> s.charAt(0) == 'J' || s.charAt(0) == 'N';
        Predicate<String> endWordA = s -> s.charAt(s.length() - 1) == 'A';
        Predicate<String> word = firstWordJOrN.and(endWordA);

        System.out.println("Первая проверка на первую букву J и N и последнюю букву A: " + word.test("Word"));
        System.out.println("Вторая проверка на первую букву J и N и последнюю букву A: " + word.test("Jword"));
        System.out.println("Третья проверка на первую букву J и N и последнюю букву A: " + word.test("JwordA"));


        System.out.println("Лямбда выражение для HeavyBox");
        Consumer<HeavyBox> send = box -> System.out.println("Отправляем ящик с весом " + box.getWeight());
        Consumer<HeavyBox> shipped = box -> System.out.printf("Отгрузили ящик с весом %d%n", box.getWeight());
        Consumer<HeavyBox> pipeline = send.andThen(shipped);

        HeavyBox box1 = new HeavyBox(100);
        pipeline.accept(box1);

        System.out.println("Лямбда для Function: ");

        Function<Integer, String> checkNumber = num ->{
            if(num == 0){
                return "Ноль";
            }
            else if(num > 0){
                return "Положительное число";
            }
            else{
                return "Отрицательное число";
            }
        };

        int[] numbersTest = new int[]{100, -100, 0};
        for (int i : numbersTest) {
            System.out.println("Для числа " + i + ": " + checkNumber.apply(i));
        }

        System.out.println("Лямбда для Supplier: ");
        Supplier<Integer> randomValue = ()-> (int)(Math.random() * 11);

        System.out.println("Рандомное число: " + randomValue.get());

        System.out.println("Проверяем нашу аннотацию DeprecatedEx: ");

        HandlerClassMethod.checkClass(OldMethodOrClass.class);
    }
}

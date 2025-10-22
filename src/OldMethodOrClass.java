@DeprecatedEx(message = "Используйте новый класс NewMethodOrClass")
public class OldMethodOrClass {
    @DeprecatedEx(message = "Используйте новый метод newMethod")
    public void oldMethod() {
        System.out.println("oldMethod");
    }

    public void newMethod() {
        System.out.println("newMethod");
    }
}

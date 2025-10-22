import java.lang.reflect.Method;

public class HandlerClassMethod {
    public static void checkClass(Class<?> cls) {
        if (cls == null) return;

        DeprecatedEx classAnnot = cls.getAnnotation(DeprecatedEx.class);
        if (classAnnot != null) {
            System.out.println("Класс " + cls.getName() + " устарел. альтернатива: " + classAnnot.message());
        }

        Method[] methods = cls.getDeclaredMethods();
        for (Method m : methods) {
            DeprecatedEx methodAnnot = m.getAnnotation(DeprecatedEx.class);
            if (methodAnnot != null) {
                System.out.println("Метод " + m.getName() + " устарел. альтернатива: " + methodAnnot.message());
            }
        }
    }
}

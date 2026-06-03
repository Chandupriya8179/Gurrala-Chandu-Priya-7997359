import java.lang.reflect.*;

class Demo {
    public void show(String name, int age) {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public void hello() {
        System.out.println("Hello Reflection");
    }
}

public class ReflectionExample {
    public static void main(String[] args) throws Exception {

        Class<?> c = Class.forName("Demo");

        System.out.println("Methods in Demo class:\n");

        Method[] methods = c.getDeclaredMethods();

        for (Method m : methods) {
            System.out.print("Method Name: " + m.getName());

            Parameter[] p = m.getParameters();

            System.out.print(" | Parameters: ");

            for (Parameter param : p) {
                System.out.print(param.getType().getSimpleName() + " ");
            }

            System.out.println();
        }

        Object obj = c.getDeclaredConstructor().newInstance();

        Method method = c.getMethod("show", String.class, int.class);

        System.out.println("\nInvoking Method:\n");

        method.invoke(obj, "Priya", 20);
    }
}
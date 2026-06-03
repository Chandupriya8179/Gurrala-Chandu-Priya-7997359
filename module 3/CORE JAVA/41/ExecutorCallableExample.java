import java.util.concurrent.*;

public class ExecutorCallableExample {

    public static void main(String[] args) throws Exception {

        ExecutorService service = Executors.newFixedThreadPool(3);

        Callable<String> task1 = () -> "Task 1 Completed";
        Callable<String> task2 = () -> "Task 2 Completed";
        Callable<String> task3 = () -> "Task 3 Completed";

        Future<String> f1 = service.submit(task1);
        Future<String> f2 = service.submit(task2);
        Future<String> f3 = service.submit(task3);

        System.out.println(f1.get());
        System.out.println(f2.get());
        System.out.println(f3.get());

        service.shutdown();
    }
}
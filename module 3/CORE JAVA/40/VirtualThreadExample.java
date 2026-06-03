public class VirtualThreadExample {
    public static void main(String[] args) throws Exception {

        int count = 100000;

        long startVirtual = System.currentTimeMillis();

        Thread[] virtualThreads = new Thread[count];

        for (int i = 0; i < count; i++) {
            int num = i;
            virtualThreads[i] = Thread.startVirtualThread(() -> {
                System.out.println("Virtual Thread: " + num);
            });
        }

        for (Thread t : virtualThreads) {
            t.join();
        }

        long endVirtual = System.currentTimeMillis();

        System.out.println("Virtual threads time: " + (endVirtual - startVirtual) + " ms");

        long startNormal = System.currentTimeMillis();

        Thread[] normalThreads = new Thread[count];

        for (int i = 0; i < count; i++) {
            int num = i;
            normalThreads[i] = new Thread(() -> {
                System.out.println("Normal Thread: " + num);
            });
            normalThreads[i].start();
        }

        for (Thread t : normalThreads) {
            t.join();
        }

        long endNormal = System.currentTimeMillis();

        System.out.println("Normal threads time: " + (endNormal - startNormal) + " ms");
    }
}
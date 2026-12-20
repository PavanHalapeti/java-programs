public class ThreadEx {
    static Thread make(String name, String msg, int ms) {
        return new Thread(() -> {
            for (int i = 0; i < 100; i++) {
                try { Thread.sleep(ms); } catch (Exception e) {}
                System.out.println(msg);
            }
        }, name);
    }

    public static void main(String[] args) {
        Thread[] t = { make("One", "Good Morning", 1000), make("Two", "Hello ", 2000), make("Three", "Wel come", 3000) };
        for (Thread x : t) System.out.println(x);
        System.out.println(Thread.currentThread());
        for (Thread x : t) x.start();
    }
}
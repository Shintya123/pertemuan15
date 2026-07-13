public class LoggerSingleton {

    private static LoggerSingleton instance;

    // Private constructor agar objek tidak bisa dibuat dari luar class
    private LoggerSingleton() {
    }

    public static LoggerSingleton getInstance() {
        if (instance == null) {
            instance = new LoggerSingleton();
        }
        return instance;
    }

    public void catat(String event) {
        System.out.println("LOG SERVER: " + event);
    }
}
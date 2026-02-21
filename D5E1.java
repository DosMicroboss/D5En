import java.io.*;
import java.util.*;

public class Main {
    static class ConfigurationManager {

        private static volatile ConfigurationManager instance;
        private Map<String, String> settings;

        private ConfigurationManager() {
            settings = new HashMap<>();
        }

        public static ConfigurationManager getInstance() {
            if (instance == null) {
                synchronized (ConfigurationManager.class) {
                    if (instance == null) {
                        instance = new ConfigurationManager();
                    }
                }
            }
            return instance;
        }

        public synchronized void set(String key, String value) {
            settings.put(key, value);
        }

        public synchronized String get(String key) {
            if (!settings.containsKey(key))
                throw new RuntimeException("Настройка не найдена: " + key);
            return settings.get(key);
        }

        public synchronized void loadFromFile(String path) throws IOException {
            File file = new File(path);
            if (!file.exists())
                throw new FileNotFoundException("Файл не найден");

            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;

            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] parts = line.split("=");
                if (parts.length != 2)
                    throw new RuntimeException("Ошибка строки: " + line);

                settings.put(parts[0].trim(), parts[1].trim());
            }
            reader.close();
        }

        public synchronized void saveToFile(String path) throws IOException {
            BufferedWriter writer = new BufferedWriter(new FileWriter(path));

            for (Map.Entry<String, String> entry : settings.entrySet()) {
                writer.write(entry.getKey() + "=" + entry.getValue());
                writer.newLine();
            }

            writer.close();
        }
    }

    static class TestThread extends Thread {
        private String name;

        public TestThread(String name) {
            this.name = name;
        }

        @Override
        public void run() {
            ConfigurationManager config = ConfigurationManager.getInstance();
            System.out.println(name + " instance hash: " + config.hashCode());
        }
    }

    public static void main(String[] args) {

        try {
            ConfigurationManager config = ConfigurationManager.getInstance();

            config.set("theme", "dark");
            config.set("language", "ru");

            config.saveToFile("config.txt");

            config.loadFromFile("config.txt");

            System.out.println("Theme = " + config.get("theme"));

        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        System.out.println("\nПроверка потоков:");

        Thread t1 = new TestThread("Thread1");
        Thread t2 = new TestThread("Thread2");
        Thread t3 = new TestThread("Thread3");

        t1.start();
        t2.start();
        t3.start();
    }
}
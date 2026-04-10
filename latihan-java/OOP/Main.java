// File: Main.java — coba jalankan ini
public class Main {
    public static void main(String[] args) {
        // Polymorphism - bisa ditampung dalam tipe parent
        Sensor[] sensors = {
                new Camera("CAM-001", "Dek Depan", 1080),
                new Radar("RAD-001", "Menara", 50),
                new Camera("CAM-002", "Ruang Mesin", 4096)
        };

        for (Sensor s : sensors) {
            s.activate();
        }
    }
}
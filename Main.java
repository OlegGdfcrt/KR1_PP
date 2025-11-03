import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

class Hotel {
    String city;
    String name;
    int stars;

    public Hotel(String city, String name, int stars) {
        this.city = city;
        this.name = name;
        this.stars = stars;
    }
}

class HotelManager {
    private List<Hotel> hotels = new ArrayList<>();

    public void readFromFile(String filename) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader(filename));
        String line;
        String currentCity = null;

        while ((line = br.readLine()) != null) {
            line = line.trim();

            if (line.isEmpty()) {
                currentCity = null;
            } else if (currentCity == null) {
                currentCity = line;
            } else {
                String[] parts = line.split("\\s+", 2);
                String hotelName = parts[0].trim();
                int stars = Integer.parseInt(parts[1].trim());
                hotels.add(new Hotel(currentCity, hotelName, stars));
            }
        }
        br.close();
        System.out.println("Данные успешно загружены. Загружено отелей: " + hotels.size());
    }

    public void findHotelsByCity(String cityName) {
        System.out.println("\nОтели в городе '" + cityName + "'");

        boolean found = false;
        for (Hotel hotel : hotels) {
            if (hotel.city.equalsIgnoreCase(cityName)) {
                System.out.println("  " + hotel.name + " " + hotel.stars + " звезды");
                found = true;
            }
        }

        if (!found) {
            System.out.println("Отели в городе '" + cityName + "' не найдены.");
        }
    }

    public void findCitiesByHotelName(String hotelName) {
        System.out.println("\nГорода с отелем '" + hotelName + "'");

        Set<String> cities = new TreeSet<>();

        for (Hotel hotel : hotels) {
            if (hotel.name.equalsIgnoreCase(hotelName)) {
                cities.add(hotel.city);
            }
        }

        if (cities.isEmpty()) {
            System.out.println("Отель с названием '" + hotelName + "' не найден.");
        } else {
            for (String city : cities) {
                System.out.println("  " + city);
            }
        }
    }

    public void displayMenu() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nМЕНЮ УПРАВЛЕНИЯ ОТЕЛЯМИ");
            System.out.println("1. Найти отели по городу");
            System.out.println("2. Найти города по названию отеля");
            System.out.println("0. Выход");
            System.out.print("Выберите действие: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Введите название города: ");
                    String city = scanner.nextLine();
                    findHotelsByCity(city);
                    break;
                case 2:
                    System.out.print("Введите название отеля: ");
                    String hotel = scanner.nextLine();
                    findCitiesByHotelName(hotel);
                    break;
                case 0:
                    System.out.println("Выход из программы...");
                    return;
                default:
                    System.out.println("Неверный выбор. Попробуйте снова.");
            }
        }
    }

    public static void main(String[] args) throws Exception {
        HotelManager manager = new HotelManager();

        System.out.println("Загрузка данных из файла hotel.txt...");
        manager.readFromFile("hotel.txt");

        manager.displayMenu();
    }
}
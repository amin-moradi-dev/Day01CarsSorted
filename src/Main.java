import java.io.*;
import java.util.*;

public class Main {
    static ArrayList<Car> parking = new ArrayList<>();

    public static void main(String[] args) {
        readDataFromFile();

        System.out.println("Original list:");
        parking.forEach(System.out::println);

        Collections.sort(parking);
        System.out.println("\nSorted by makeModel:");
        parking.forEach(System.out::println);

        parking.sort(Comparator.comparingDouble(c -> c.engineSizeL));
        System.out.println("\nSorted by engineSizeL:");
        parking.forEach(System.out::println);

        parking.sort((c1, c2) -> Integer.compare(c1.prodYear, c2.prodYear));
        System.out.println("\nSorted by prodYear:");
        parking.forEach(System.out::println);

        parking.sort(Comparator.comparingInt((Car c) -> c.prodYear)
                .thenComparing(c -> c.makeModel));
        System.out.println("\nSorted by prodYear then makeModel:");
        parking.forEach(System.out::println);
    }

    static void readDataFromFile() {
        String fileName = "cars.txt";
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length == 3) {
                    String makeModel = parts[0].trim();
                    double engine = Double.parseDouble(parts[1].trim());
                    int year = Integer.parseInt(parts[2].trim());
                    parking.add(new Car(makeModel, engine, year));
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format: " + e.getMessage());
        }
    }
}

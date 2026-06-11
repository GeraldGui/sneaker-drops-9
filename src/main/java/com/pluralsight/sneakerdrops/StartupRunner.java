package com.pluralsight.sneakerdrops;

import com.pluralsight.sneakerdrops.data.BrandRepository;
import com.pluralsight.sneakerdrops.data.SneakerRepository;
import com.pluralsight.sneakerdrops.models.Brand;
import com.pluralsight.sneakerdrops.models.Sneaker;
import com.pluralsight.sneakerdrops.service.DropService;
import com.pluralsight.sneakerdrops.service.InventoryService;
import com.pluralsight.sneakerdrops.service.SneakerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class StartupRunner implements CommandLineRunner {

    private final SneakerService sneakerService;

    @Autowired
    public StartupRunner(SneakerService sneakerService) {
        this.sneakerService = sneakerService;
    }

    @Override
    public void run(String... args) throws Exception {
        sneakerService.seedIfEmpty();

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n--- Sneaker Library ---");
            System.out.println("1) List all sneakers");
            System.out.println("2) Find by model");
            System.out.println("3) Find by price");
            System.out.println("4) Find by year");
            System.out.println("5) Search");
            System.out.println("6) Find by Id");
            System.out.println("7) Add sneaker");
            System.out.println("8) Update sneaker");
            System.out.println("9) Delete sneaker");
            System.out.println("10) Search by brand");
            System.out.println("0) Quit");
            System.out.print("Your Choice: ");

            switch (scanner.nextInt()) {
                case 1 -> listSneakers();
                case 2 -> findByModel(scanner);
                case 3 -> findByPrice(scanner);
                case 4 -> findByYear(scanner);
                case 5 -> findBySearch(scanner);
                case 6 -> viewById(scanner);
                case 7 -> addSneaker(scanner);
                case 8 -> updateSneakerPrice(scanner);
                case 9 -> deleteSneaker(scanner);
                case 10 -> searchByBrand(scanner);
                case 0 -> running = false;
                default -> System.out.println("Wrong Input!");
            }
        }
    }


    private void listSneakers() {
        System.out.println("You have " + sneakerService.count() + " sneakers:");
        for (Sneaker sneaker : sneakerService.allSneakers()) {
            System.out.printf("%d - %s ($%.2f %d) %s%n", sneaker.getId(), sneaker.getModel(), sneaker.getPrice(), sneaker.getReleaseYear(), sneaker.getBrand().getName());
        }
    }

    private void findByModel(Scanner scanner) {
        scanner.nextLine();
        System.out.print("Model: ");
        String model = scanner.nextLine();

        for (Sneaker sneaker : sneakerService.byModel(model)) {
            System.out.println(sneaker.getModel());
        }
    }

    private void findByPrice(Scanner scanner) {
        System.out.print("Price: ");
        double price = scanner.nextDouble();

        for (Sneaker sneaker : sneakerService.byMaxPrice(price)) {
            System.out.printf("%s ($%.2f)%n", sneaker.getModel(), sneaker.getPrice());
        }
    }

    private void findByYear(Scanner scanner) {
        System.out.print("Year: ");
        int year = scanner.nextInt();

        for (Sneaker sneaker : sneakerService.byYear(year)) {
            System.out.println(sneaker.getModel() + "(" + sneaker.getReleaseYear() + ")");
        }
    }

    private void findBySearch(Scanner scanner) {
        System.out.print("Enter your max price range: ");
        double price = scanner.nextDouble();

        System.out.print("Enter your min year: ");
        int year = scanner.nextInt();
        scanner.nextLine();

        for (Sneaker sneaker : sneakerService.search(price, year)) {
            System.out.printf("%s ($%.2f %d)%n", sneaker.getModel(), sneaker.getPrice(), sneaker.getReleaseYear());
        }

    }

    private void viewById(Scanner scanner) {
        System.out.print("Sneaker id: ");
        long id = scanner.nextLong();

        Sneaker sneaker = sneakerService.byId(id);

        if (sneaker == null) {
            System.out.println("No sneaker with that id.");
        } else {
            System.out.printf("%d - %s ($%.2f)", sneaker.getId(), sneaker.getModel(), sneaker.getPrice());
        }
    }

    private void addSneaker(Scanner scanner) {
        scanner.nextLine();
        System.out.print("Model: ");
        String model = scanner.nextLine();
        System.out.print("Price: ");
        double price = scanner.nextDouble();
        System.out.print("Year: ");
        int year = scanner.nextInt();

        System.out.println("Choose a brand: ");
        for (Sneaker brand : sneakerService.allSneakers()) {
            System.out.println(brand.getId() + " - " + brand.getBrand().getName());
        }
        long brandId = scanner.nextLong();

        sneakerService.addSneaker(model, year, price, brandId);
        System.out.println("Added Sneaker!");
    }

    private void updateSneakerPrice(Scanner scanner) {
        System.out.print("Sneaker id: ");
        long id = scanner.nextLong();

        System.out.print("New price: ");
        double newPrice = scanner.nextDouble();
        sneakerService.updatePrice(id, newPrice);
        System.out.println("Updated Price!");
    }

    private void deleteSneaker(Scanner scanner) {
        System.out.print("Sneaker id: ");
        long id = scanner.nextLong();
        sneakerService.deleteSneaker(id);
        System.out.println("Deleted Sneaker");
    }

    private void searchByBrand(Scanner scanner) {
        scanner.nextLine();
        System.out.print("Brand: ");
        String brand = scanner.nextLine();

        for (Sneaker sneaker : sneakerService.byBrand(brand)) {
            System.out.println(sneaker.getModel());
        }
    }
}

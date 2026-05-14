package main;
import java.util.*;
import java.util.Scanner;
public class PokedexApp {
    public static void main(String[] args) {
        Pokedex pokedex = new Pokedex();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n=== GEN 1 POKEDEX ===");
            System.out.println("1. Search by name");
            System.out.println("2. Search by dex number");
            System.out.println("3. Search by type");
            System.out.println("4. View all");
            System.out.println("5. Exit");
            System.out.print("Choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = scanner.nextLine();
                    Pokemon p = pokedex.searchByName(name);
                    System.out.println(p != null ? p : "Not found");
                    break;
                case 2:
                    System.out.print("Enter dex number: ");
                    int dex = scanner.nextInt();
                    Pokemon p2 = pokedex.searchByNumber(dex);
                    System.out.println(p2 != null ? p2 : "Not found");
                    break;
                case 3:
                    System.out.print("Enter type: ");
                    String type = scanner.nextLine();
                    pokedex.searchByType(type).forEach(System.out::println);
                    break;
                case 4:
                    pokedex.displayAll();
                    break;
                case 5:
                    running = false;
                    break;
            }
        }
        scanner.close();
    }
}

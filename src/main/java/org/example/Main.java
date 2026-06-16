package org.example;
import java.util.Scanner;

public class Main {
    static String[] names = {"Fajr", "Dhuhr", "Asr", "Maghrib", "Isha"};
    static String[] times = {"05:00 AM", "12:30 PM", "04:00 PM", "06:45 PM", "08:15 PM"};
    static int current = 0;
    static int total = 5;

    static void ringNext() {
        System.out.println("\n*** AZAN TIME ***");
        System.out.println("Prayer : " + names[current]);
        System.out.println("Time   : " + times[current]);
        System.out.println("*****************");
        current = (current + 1) % total;
    }
    static void showNext() {
        System.out.println("Next prayer : " + names[current] + " at " + times[current]);
    }
    static void displayAll() {
        System.out.println("\n--- All Prayer Times ---");
        for (int i = 0; i < total; i++) {
            System.out.println((i + 1) + ". " + names[i] + " --> " + times[i]);
        }
        System.out.println("(After Isha, Fajr begins again)");
        System.out.println("------------------------");
    }
    static void updateTime(String prayerName, String newTime, Scanner scanner) {
        for (int i = 0; i < total; i++) {
            if (names[i].equalsIgnoreCase(prayerName)) {
                times[i] = newTime;
                System.out.println("Updated! " + names[i] + " is now at " + newTime);
                return;
            }
        }
        System.out.println("Prayer not found. Check spelling.");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("==============================");
        System.out.println("   Namaz Time Reminder App   ");
        System.out.println("==============================");
        while (true) {
            System.out.println("\n1. Ring next azan");
            System.out.println("2. Show next prayer");
            System.out.println("3. Show all prayer times");
            System.out.println("4. Update a prayer time");
            System.out.println("5. Exit");
            System.out.print("Choose: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                ringNext();
                showNext();
            } else if (choice == 2) {
                showNext();
            } else if (choice == 3) {
                displayAll();
            } else if (choice == 4) {
                System.out.print("Enter prayer name (e.g. Fajr): ");
                String name = scanner.nextLine();
                System.out.print("Enter new time (e.g. 05:15 AM): ");
                String time = scanner.nextLine();
                updateTime(name, time, scanner);
            } else if (choice == 5) {
                System.out.println("-------.--------.--------");
                scanner.close();
                return;
            } else {
                System.out.println("Invalid. Try again.");
            }
        }
    }
}

package Practic;

// Main.java — основная программа с динамическим массивом

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите количество работников: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // потребление остатка строки

        // Динамическое выделение памяти под массив объектов
        Worker[] workers = new Worker[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Ввод данных для работника " + (i + 1) + " ---");
            System.out.print("Фамилия и инициалы: ");
            String fullName = scanner.nextLine();
            System.out.print("Должность: ");
            String position = scanner.nextLine();
            System.out.print("Зарплата: ");
            double salary = scanner.nextDouble();
            System.out.print("Год поступления на работу: ");
            int hireYear = scanner.nextInt();
            scanner.nextLine(); // очистка буфера

            workers[i] = new Worker(fullName, position, salary, hireYear);
        }

        System.out.print("\nВведите минимальный стаж (в годах): ");
        int minExperience = scanner.nextInt();

        // Поиск работников со стажем больше minExperience
        boolean found = false;
        System.out.println();
        for (Worker w : workers) {
            if (w.getExperience() > minExperience) {
                System.out.println("- " + w.getFullName());
                found = true;
            }
        }

        if (!found) {
            System.out.println("Работников со стажем более " + minExperience + " лет не найдено.");
        }

        scanner.close();
    }
}
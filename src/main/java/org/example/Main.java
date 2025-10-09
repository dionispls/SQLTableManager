package org.example;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws SQLException {
        System.out.println("Введите 'start', чтобы начать программу или 'exit' чтобы выйти.");

        Scanner scanner = new Scanner(System.in);
        while (true) {
            String command = scanner.nextLine();

            if (command.equals("exit")) {
                System.out.println("Пока!");
                break;
            }
            else if (command.equals("start")) {
                System.out.println("Привет!");
                runApp(scanner);
            }
        }
    }

    private static void runApp(Scanner scanner) throws SQLException {
        String dbFilePath = "data/app_database.db";
        TableManager tm = new TableManager(dbFilePath);

        tm.init();

        while (true) {
            System.out.println("""
                    Чтобы получить все записи - введите "1"
                    Чтобы получить одну запись - введите "2"
                    Чтобы добавить новую запись - введите "3"
                    """);
            String choice = scanner.nextLine();

            if (choice.equals("exit")) {
                exitFromApp();
            }

            switch (choice) {
                case "1" -> getAllRecords(tm);
                case "2" -> getByIdRecord(scanner, tm);
                case "3" -> insertRecord(scanner, tm);
            }
        }
    }

    private static void getAllRecords(TableManager tm) throws SQLException {
        List<Record> records = tm.getAll();
        if (records.isEmpty()) {
            System.out.println("Таблица пустая.");
        }
        else {
            for (Record record : records) {
                System.out.println(record);
            }
        }
    }

    private static void getByIdRecord(Scanner scanner, TableManager tm) throws SQLException {
        if (tm.isTableEmpty()) {
            System.out.println("Таблица пустая.");
        }
        else {
        System.out.print("Введите ID записи: ");
        String input = scanner.nextLine();
        if (input.equals("exit")) {
            exitFromApp();
        }

        try {
            int id = Integer.parseInt(input);
            Record records = tm.getById(id);
            if (records == null) {
                System.out.println("Запись с ID=" + id + " не найдена.");
            }
            else {
                System.out.println("Найденная запись: " + records);
            }
        } catch (NumberFormatException e) {
            System.out.println("ID - это число.");
        }
    }
    }

    private static void insertRecord(Scanner scanner, TableManager tm) throws SQLException {
        System.out.print("Имя: ");
        String name = scanner.nextLine();
        if (name.equalsIgnoreCase("exit")) exitFromApp();

        int age = 0;
        while (true) {
            System.out.print("Возраст: ");
            String ageStr = scanner.nextLine();
            if (ageStr.equalsIgnoreCase("exit")) exitFromApp();
            try {
                age = Integer.parseInt(ageStr);
                break;
            }
            catch (NumberFormatException e){
                System.out.println("Возраст - это число.");
            }
        }

        System.out.print("Email: ");
        String email = scanner.nextLine();
        if (email.equalsIgnoreCase("exit")) exitFromApp();

        System.out.print("Город: ");
        String city = scanner.nextLine();
        if (city.equalsIgnoreCase("exit")) exitFromApp();

        int newId = tm.insert(name, age, email, city);
        System.out.println("Запись добавлена. ID = " + newId);
    }

    private static void exitFromApp() {
        System.out.println("Пока!");
        System.exit(0);
    }
}

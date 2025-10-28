package org.example;

import org.example.dto.UserDto;
import org.example.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class Main {
    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    @Bean
    public CommandLineRunner run(UserService service) {
        return args -> {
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
                    runApp(scanner, service);
                }
            }
        };
    }

    private void runApp(Scanner scanner, UserService service) {
        while (true) {
            System.out.println("""
                    Чтобы получить все записи - введите "1"
                    Чтобы получить одну запись - введите "2"
                    Чтобы добавить новую запись - введите "3"
                    """);
            String choice = scanner.nextLine();

            if (choice.equals("exit")) System.exit(0);

            switch (choice) {
                case "1" -> {
                    List<UserDto> users = service.getAll();
                    if (users.isEmpty()) System.out.println("Пусто.");
                    else users.forEach(System.out::println);
                }
                case "2" -> {
                    System.out.print("Введите ID: ");
                    int id = Integer.parseInt(scanner.nextLine());
                    UserDto user = service.getById(id);
                    if (user == null) {
                        System.out.println("Не найдено");
                    } else {
                        System.out.println(user);
                    }
                }
                case "3" -> {
                    UserDto dto = new UserDto();
                    System.out.print("Имя: ");
                    dto.setName(scanner.nextLine());
                    System.out.print("Возраст: ");
                    dto.setAge(Integer.parseInt(scanner.nextLine()));
                    System.out.print("Email: ");
                    dto.setEmail(scanner.nextLine());
                    System.out.print("Город: ");
                    dto.setCity(scanner.nextLine());
                    UserDto userdto = service.insert(dto);
                    System.out.println("Добавлен: " + userdto);
                }
            }
        }
    }
}

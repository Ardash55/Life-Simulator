package org.example;
import java.util.Scanner;

public class GameApp {
    public Player player = new Player("name", 20, 20);
    public GameTime gameTime = new GameTime();
    public Scanner sc = new Scanner(System.in);
    public void start() {
//        System.out.println("Имя персонажа - " + player.getName());
//        System.out.println("Возраст персонажа - " + player.getAge());
//        System.out.println("Деньги персонажа - " + player.getMoney());

        while (true) {
            menu();
        }
    }

    public void menu() {
        System.out.println(gameTime.getMonth() + " месяц");
        System.out.println(gameTime.getYear() + " год");
        System.out.println("Возраст персонажа - " + player.getAge());

        System.out.println("1. Следующий месяц");
        int choice = sc.nextInt();

        switch (choice) {
            case 1 -> plusMonth();
        }
    }

    public void plusMonth() {
        gameTime.plusMonth();
        if (gameTime.getMonth() == 1) {
            player.plusAge();
        }
    }
}

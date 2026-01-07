package org.example;

public class GameApp {
    public Player player = new Player("name", 20, 20);
    public GameTime gameTime = new GameTime();
    public void start() {
        System.out.println("Имя персонажа - " + player.getName());
        System.out.println("Возраст персонажа - " + player.getAge());
        System.out.println("Деньги персонажа - " + player.getMoney());
        System.out.println(gameTime.getMonth() + " месяц");
        System.out.println(gameTime.getYear() + " год");
    }
}

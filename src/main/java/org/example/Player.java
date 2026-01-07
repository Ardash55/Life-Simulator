package org.example;

public class Player {
    private String name;
    private int age;
    private int money;

    Player(String name, int age, int money) {
        this.name = name;
        this.age = age;
        this.money = money;
    }

    public String getName() {
        return this.name;
    }

    public int getAge() {
        return this.age;
    }

    public int getMoney() {
        return this.money;
    }

    public void plusMoney(int amount) {
        this.money += amount;
    }

    public void minusMoney(int amount) {
        this.money -= amount;
    }

    public void plusAge() {
        this.age++;
    }
}

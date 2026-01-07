package org.example;

public class GameTime {
    private int month;
    private int year;

    GameTime () {
        this.month = 1;
        this.year = 1;
    }

    public int getMonth() {
        return this.month;
    }

    public int getYear() {
        return this.year;
    }

    public void plusYear() {
        this.year ++;
    }

    public void plusMounth() {
        if (this.getMonth() < 12) {
            this.month++;
        } else {
            this.plusYear();
            this.month = 1;
        }
    }
}

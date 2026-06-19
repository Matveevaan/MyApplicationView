package com.example.myapplicationview;

public class Animal {
    private String name;
    private String type;

    private String emoji;

    public Animal(String name, String type, String emoji) {
        this.name = name;
        this.type = type;
        this.emoji = emoji;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public String getEmoji() {
        return emoji;
    }
}
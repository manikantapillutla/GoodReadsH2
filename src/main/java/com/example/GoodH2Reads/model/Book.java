package com.example.GoodH2Reads.model;

public class Book {
    private int Id;
    private String name;
    private String imageUrl;

    public Book(int id, String name, String imageUrl) {
        Id = id;
        this.name = name;
        this.imageUrl = imageUrl;
    }

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

}

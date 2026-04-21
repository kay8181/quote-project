package com.pluralsight;

public class Quote {
    private String text;
    private String author;
    private int year;
    private String category;

    public Quote(String text, String author, int year, String category) {
        this.text = text;
        this.author = author;
        this.year = year;
        this.category = category;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        if (author == null || author.length() < 2) {
            throw new IllegalArgumentException("Author name is too short"); // Makes sure quote won't be less than 2 characters
        }
        this.author = author;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
    @Override
    public String toString() {
        return "Quote: " + text + " Author: " + author + ", Year: " + year + ", Category: " + category;

    }
}

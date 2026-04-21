package com.pluralsight;

import java.util.ArrayList;

public class QuoteManager {
    private ArrayList<Quote> quotes;

    public QuoteManager() {
        quotes = new ArrayList<>();
        loadQuotes();
    }

    private void loadQuotes() {
        quotes.add(new Quote(
                "\"The only thing we have to fear is fear itself.\"",
                "Franklin D. Roosevelt",
                1933,
                "Speech"
        ));

        quotes.add(new Quote(
                "\"Brevity is the soul of wit.\"",
                "William Shakespeare",
                1602,
                "Literature"
        ));

        quotes.add(new Quote(
                "\"Stay hungry, stay foolish.\"",
                "Steve Jobs",
                2005,
                "Motivation"
        ));

        quotes.add(new Quote(
                "\"Heal the world, make it a better place.\"",
                "Michael Jackson",
                1992,
                "Wisdom"
        ));

        quotes.add(new Quote(
                "\"The only way to do great work is to love what you do.\"",
                "Steve Jobs",
                2005,
                "Motivation"
        ));

        quotes.add(new Quote(
                "\"Innovation distinguishes between a leader and a follower.\"",
                "Steve Jobs",
                2001,
                "Technology"
        ));
    }

    public ArrayList<Quote> getQuotes() {
        return quotes;
    }

    public void printAllQuotes() {
        for (Quote q : quotes) {
            System.out.println(q);
        }
    }
}

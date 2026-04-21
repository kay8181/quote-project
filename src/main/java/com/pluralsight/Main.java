package com.pluralsight;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Quote q1= new Quote ("\"I think, therefore I am.\"","René Descartes", 1637,"Philosophical Statement" );

        System.out.println(q1);

        QuoteManager manager = new QuoteManager();
        manager.printAllQuotes();


    }
}
package ru.netology.qa;

public class Main {
    public static void main(String[] args) {
        Post post = new Post();
        post.name = "Иван";
        // заполните другие поля
        post.passport = "4444 № 444444";
        post.surname = "Иванов";
        post.patronomyc = "Иванович";
        post.subscription = Boolean.parseBoolean("true");
        post.phone = "+7 (999) 999-99-99";

        post.birthdate = new FormDate();
        post.birthdate.day = 13;
        post.birthdate.month = 2;
        post.birthdate.year = 3;
    }
}
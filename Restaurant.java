package com.logicalstatements;

import java.util.Scanner;

public class Restaurant {

    static Scanner sc = new Scanner(System.in);
    static int total = 0;

    public static void main(String[] args) {

        System.out.println("===== Welcome to JyothiLaxmi Restaurant =====");
        System.out.println("Choose Meal Type:");
        System.out.println("1. Breakfast");
        System.out.println("2. Lunch");
        System.out.println("3. Dinner");

        int choice = sc.nextInt();

        switch (choice) {
            case 1 -> breakfastMenu();
            case 2 -> lunchMenu();
            case 3 -> dinnerMenu();
            default -> System.out.println("Invalid Selection");
        }

        System.out.println("Total Bill = ₹" + total);
        System.out.println("Thank you for visiting!");
    }

    static void breakfastMenu() {

        System.out.println("Breakfast Menu");
        System.out.println("1. Idli - ₹40");
        System.out.println("2. Dosa - ₹60");
        System.out.println("3. Poori - ₹50");

        int item = sc.nextInt();
        System.out.println("Enter Quantity:");
        int qty = sc.nextInt();

        int price = 0;

        switch (item) {
            case 1 -> price = 40;
            case 2 -> price = 60;
            case 3 -> price = 50;
            default -> System.out.println("Invalid Item");
        }

        total = price * qty;
    }

    static void lunchMenu() {

        System.out.println("Lunch Menu");
        System.out.println("1. Veg Meals - ₹120");
        System.out.println("2. Chicken Biryani - ₹220");
        System.out.println("3. Fried Rice - ₹150");

        int item = sc.nextInt();
        System.out.println("Enter Quantity:");
        int qty = sc.nextInt();

        int price = 0;

        switch (item) {
            case 1 -> price = 120;
            case 2 -> price = 220;
            case 3 -> price = 150;
        }

        total = price * qty;
    }

    static void dinnerMenu() {

        System.out.println("Dinner Menu");
        System.out.println("1. Chapathi - ₹80");
        System.out.println("2. Paneer Curry - ₹180");
        System.out.println("3. Chicken Curry - ₹250");

        int item = sc.nextInt();
        System.out.println("Enter Quantity:");
        int qty = sc.nextInt();

        int price = 0;

        switch (item) {
            case 1 -> price = 80;
            case 2 -> price = 180;
            case 3 -> price = 250;
        }

        total = price * qty;
    }
}
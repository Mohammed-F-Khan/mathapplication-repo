package com.pluralsight;

public class MathApp {
    public static void main(String[] args) {

        // Question 1
        // My variables
        double bobSalary = 599780;
        double garySalary = 894689;

        // solution
        double highestSalary = Math.max(bobSalary, garySalary);
        System.out.println("The highest salary is " + highestSalary);

        // Question 2
        // My variables
        double carPrice = 295678;
        double truckPrice = 368467;
        // solution
        double smallestPrice = Math.min(carPrice, truckPrice);
        System.out.println("The smallest price is " + smallestPrice);

        // Question 3
        // My variables
        double radius = 7.25;
        double area = Math.PI * radius * radius;
        System.out.println("The area of circle is " +  area);

        // Question 4
        // My variables
        double number = 5.0;
        double squareRoot = Math.sqrt(number);
        System.out.printf("The square root of %.2f is %.2f%n", number, squareRoot);

        // Question 5
        // My variables
        double x1 = 5, y1 = 10;
        double x2 = 85, y2 = 50;
        //solution
        double distance = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
        System.out.printf("The distance between the points is %.2f%n", distance);

        // Question 6
        // My variables
        double value = -3.8;
        // solution
        double absouluteValue = Math.abs(value);
        System.out.println("The absolute value is " + absouluteValue);

        // Question 7
        // My variables
        double randomNumber = Math.random();
        System.out.println(" A random number between 0 and 1: " + randomNumber);

        // Question 8:
        // declare variables here
        int minutesPerHour = 60;
        int hoursPerDay = 24;
        int days = 24;
        // then code solution
        int totalMinutes = minutesPerHour * hoursPerDay * days;
        long totalMilliseconds = (long) totalMinutes * 60 * 1000;
        // then use System.out.println() to display results
        System.out.println("Total minutes in 24 days: " + totalMinutes);
        System.out.println("Total milliseconds in 24 days: " + totalMilliseconds);


    }
}

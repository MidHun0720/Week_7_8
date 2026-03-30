package org.example;
import java.util.Scanner;
public class Q3 {

        public static double calculateRounds(double a, double b, double c) {
            double perimeter = a + b + c;
            double totalDistance = 5000; // 5 km in meters
            return totalDistance / perimeter;
        }

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter side 1 (in meters): ");
            double a = sc.nextDouble();

            System.out.print("Enter side 2 (in meters): ");
            double b = sc.nextDouble();

            System.out.print("Enter side 3 (in meters): ");
            double c = sc.nextDouble();

            double rounds = calculateRounds(a, b, c);

            System.out.println("Number of rounds needed to complete 5 km run: " + rounds);
        }
    }


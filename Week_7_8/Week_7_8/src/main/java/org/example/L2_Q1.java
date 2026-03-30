package org.example;
import java.util.Scanner;
public class L2_Q1 {
        public static int[] getFactors(int n) {
            int count = 0;

            for (int i = 1; i <= n; i++) {
                if (n % i == 0) {
                    count++;
                }
            }

            int[] factors = new int[count];
            int index = 0;

            for (int i = 1; i <= n; i++) {
                if (n % i == 0) {
                    factors[index++] = i;
                }
            }

            return factors;
        }

        public static int sum(int[] arr) {
            int sum = 0;
            for (int i : arr) {
                sum += i;
            }
            return sum;
        }

        public static int product(int[] arr) {
            int product = 1;
            for (int i : arr) {
                product *= i;
            }
            return product;
        }

        public static double sumOfSquares(int[] arr) {
            double sum = 0;
            for (int i : arr) {
                sum += Math.pow(i, 2);
            }
            return sum;
        }

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter a number: ");
            int num = sc.nextInt();

            int[] factors = getFactors(num);

            System.out.print("Factors: ");
            for (int i : factors) {
                System.out.print(i + " ");
            }

            System.out.println("\nSum of factors: " + sum(factors));
            System.out.println("Product of factors: " + product(factors));
            System.out.println("Sum of squares of factors: " + sumOfSquares(factors));
        }
    }


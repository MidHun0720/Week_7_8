package org.example;
import java.util.Random;
public class L3_Q1 {
        public static int sum(int[] arr) {
            int sum = 0;
            for (int i : arr) {
                sum += i;
            }
            return sum;
        }

        public static double mean(int[] arr) {
            return (double) sum(arr) / arr.length;
        }

        public static int shortest(int[] arr) {
            int min = arr[0];
            for (int i : arr) {
                if (i < min) {
                    min = i;
                }
            }
            return min;
        }

        public static int tallest(int[] arr) {
            int max = arr[0];
            for (int i : arr) {
                if (i > max) {
                    max = i;
                }
            }
            return max;
        }

        public static void main(String[] args) {
            Random rand = new Random();

            int[] heights = new int[11];

            for (int i = 0; i < heights.length; i++) {
                heights[i] = rand.nextInt(101) + 150; // 150 to 250
            }

            System.out.print("Player Heights: ");
            for (int h : heights) {
                System.out.print(h + " ");
            }

            System.out.println("\nSum of heights: " + sum(heights));
            System.out.println("Mean height: " + mean(heights));
            System.out.println("Shortest height: " + shortest(heights));
            System.out.println("Tallest height: " + tallest(heights));
        }
    }


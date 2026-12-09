import java.util.*;

class Main {
    public static void main(String[] args) {
        int[] arr = { 5, 7, 8, 3, 6, 9 };
        sumAndAverage(arr);
        bigAndSmall(arr);
        reverse(arr);
        countOddandEven(arr);
    }

    static void sumAndAverage(int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }

        double average = (double) sum / arr.length;

        System.out.println("Total sum: " + sum);
        System.out.println("Average: " + average);
    }

    static void bigAndSmall(int[] arr) {
        if (arr.length == 0) {
            System.out.println("Array is empty.");
            return;
        }

        int big = arr[0];
        int small = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > big) {
                big = arr[i];
            }
            if (arr[i] < small) {
                small = arr[i];
            }
        }

        System.out.println("Largest Value: " + big);
        System.out.println("Smallest Value: " + small);
    }

    static void reverse(int[] arr) {
        int[] reverse = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            reverse[i] = arr[arr.length - 1 - i];
        }
        System.out.println("Reversed: " + Arrays.toString(reverse));
    }

    static void countOddandEven(int[] arr) {
        int odd = 0;
        int even = 0;
        for (int i = 0; i < arr.length; i++) {

            if (arr[i] % 2 != 1) {
                odd++;
            } else {
                even++;
            }
        }
        System.err.println("Odd Count: " + odd);
        System.out.println("Even Count:" + even);
    }
}
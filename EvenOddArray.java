package com.ncu;
import java.util.Scanner;

public class EvenOddArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int arr[] = new int[n];

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int evenCount = 0, oddCount = 0;
        for (int x : arr) {
            if (x % 2 == 0) evenCount++;
            else oddCount++;
        }

        int evenArray[] = new int[evenCount];
        int oddArray[] = new int[oddCount];

        int e = 0, o = 0;
        for (int x : arr) {
            if (x % 2 == 0) evenArray[e++] = x;
            else oddArray[o++] = x;
        }

        System.out.print("Original Array: ");
        for (int x : arr) System.out.print(x + " ");
        System.out.println(" (Length = " + arr.length + ")");

        System.out.print("Even Array: ");
        for (int x : evenArray) System.out.print(x + " ");
        System.out.println(" (Length = " + evenArray.length + ")");

        System.out.print("Odd Array: ");
        for (int x : oddArray) System.out.print(x + " ");
        System.out.println(" (Length = " + oddArray.length + ")");

        sc.close();
    }
}

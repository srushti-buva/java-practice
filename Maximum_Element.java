package com.tka;

public class Maximum_Element {

    public static void main(String[] args) {

        int arr[] = {10, 30, 40, 50, 60, 70, 90, 100};

        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {

            if (max < arr[i]) {
                max = arr[i];
            }
        }

        System.out.println("Maximum Element: " + max);
    }
}
package org.example;
import java.util.ArrayList;
import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        //   Code after update 

        // Question 1
        int[] integers_Q1 = {50, -20, 0, 30, 40, 60, 10};
        if (integers_Q1[0] == integers_Q1[integers_Q1.length - 1])
            System.out.println("Output Q1: First and last element are equal (true)");
        else
            System.out.println("Output Q1: First and last element are not equal (false)");


        // Question 2
        int[] numbers_Q2 = {1, 4, 17, 7, 25, 3, 100};
        int sum = 0;

        for (int number : numbers_Q2)
            sum += number;

        double average = sum / numbers_Q2.length;

        System.out.print("Output Q2: The average of the array is: " + average + " The numbers in the array are greater than the average are: ");
        for (int number : numbers_Q2) {
            if (number > average)
                System.out.print(number + " ");
        }


        // Question 3
        int[] numbers_Q3 = {20, 30, 40};
        int larger = 0;
        if (numbers_Q3[0] > numbers_Q3[numbers_Q3.length - 1])
            larger = numbers_Q3[0];
        else
            larger = numbers_Q3[numbers_Q3.length - 1];
        System.out.println("\nOutput Q3: Larger value between first and last element : " + larger);


        // Question 4 after update
        int[] array_Q4 = {20, 30, 40};
        int[] newArray = new int[array_Q4.length];

        newArray[newArray.length-1] = array_Q4[0];
        newArray[0] = array_Q4[array_Q4.length-1];

        for (int i = 1; i < array_Q4.length-1; i++) {
            newArray[i] = array_Q4[i];
        }

        System.out.print("Output Q4: New array after swapping the first and last elements: ");
        for (int number : newArray)
            System.out.print(number + " ");


        // Question 5
        int[] array_Q5 = {2, 3, 40, 1, 5, 9, 4, 10, 7};
        ArrayList<Integer> oddElements = new ArrayList<>();
        ArrayList<Integer> evenElements = new ArrayList<>();

        for (int number : array_Q5) {
            if (number % 2 == 0)
                evenElements.add(number);
            else
                oddElements.add(number);
        }

        //add odd element
        for (int i = 0; i < oddElements.size(); i++)
            array_Q5[i] = oddElements.get(i);

        //add even element after the odd ones
        for (int i = oddElements.size(); i < array_Q5.length; i++)
            array_Q5[i] = evenElements.get(i - oddElements.size());

        System.out.print("\nOutput Q5: ");
        for (int number : array_Q5)
            System.out.print(number + " ");


        // Question 6
        int[] FirstArray = {2, 3, 6, 6, 4};
        int[] secondArray = {2, 3, 6, 6, 4};
        boolean areEqual = true;

        if (FirstArray.length == secondArray.length) {
            for (int i = 0; i < FirstArray.length; i++) {
                if (FirstArray[i] != secondArray[i]) {
                    areEqual = false;
                    break;
                }
            }
        } else
            areEqual = false;

        System.out.println("\nOutput Q6: "+areEqual);


    }
}

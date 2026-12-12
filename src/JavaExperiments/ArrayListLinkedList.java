package JavaExperiments;

import java.util.ArrayList;
import java.util.LinkedList;

public class ArrayListLinkedList {

    public static void main(String[] args) {

        // ArrayList Operations
        ArrayList<String> students = new ArrayList<>();

        // Adding elements
        students.add("Mansi");
        students.add("Rahul");
        students.add("Priya");
        students.add("Aman");

        System.out.println("ArrayList: " + students);

        // Removing an element
        students.remove("Rahul");

        System.out.println("After Removing: " + students);

        // Searching an element
        if (students.contains("Priya")) {
            System.out.println("Priya found in ArrayList");
        } else {
            System.out.println("Priya not found");
        }

        // LinkedList Operations
        LinkedList<String> fruits = new LinkedList<>();

        // Adding elements
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");

        System.out.println("\nLinkedList: " + fruits);

        // Adding element at first position
        fruits.addFirst("Orange");

        System.out.println("After addFirst: " + fruits);

        // Adding element at last position
        fruits.addLast("Grapes");

        System.out.println("After addLast: " + fruits);

        // Removing first element
        fruits.removeFirst();

        System.out.println("After removeFirst: " + fruits);

        // Removing last element
        fruits.removeLast();

        System.out.println("After removeLast: " + fruits);

        // Searching an element
        if (fruits.contains("Mango")) {
            System.out.println("Mango found in LinkedList");
        } else {
            System.out.println("Mango not found");
        }
    }
}


package JavaExperiments;

import java.util.HashSet;
import java.util.TreeSet;
import java.util.HashMap;
import java.util.TreeMap;

public class SetMapExample {

    public static void main(String[] args) {

        // HashSet
        HashSet<String> set = new HashSet<>();

        set.add("Apple");
        set.add("Banana");
        set.add("Mango");
        set.add("Apple");

        System.out.println("HashSet: " + set);

        set.remove("Banana");

        System.out.println("After removing Banana: " + set);

        System.out.println("Contains Mango: " + set.contains("Mango"));


        // TreeSet
        TreeSet<Integer> treeSet = new TreeSet<>();

        treeSet.add(50);
        treeSet.add(20);
        treeSet.add(40);
        treeSet.add(10);
        treeSet.add(30);

        System.out.println("\nTreeSet: " + treeSet);

        treeSet.remove(20);

        System.out.println("After removing 20: " + treeSet);


        // HashMap
        HashMap<Integer, String> map = new HashMap<>();

        map.put(101, "Mansi");
        map.put(102, "Rahul");
        map.put(103, "Priya");

        System.out.println("\nHashMap: " + map);

        System.out.println("Student with ID 101: " + map.get(101));

        map.remove(102);

        System.out.println("After removing ID 102: " + map);

        System.out.println("Contains ID 103: " + map.containsKey(103));


        // TreeMap
        TreeMap<Integer, String> treeMap = new TreeMap<>();

        treeMap.put(103, "Priya");
        treeMap.put(101, "Mansi");
        treeMap.put(102, "Rahul");

        System.out.println("\nTreeMap: " + treeMap);

        System.out.println("Student with ID 101: " + treeMap.get(101));

        treeMap.remove(102);

        System.out.println("After removing ID 102: " + treeMap);
    }
}


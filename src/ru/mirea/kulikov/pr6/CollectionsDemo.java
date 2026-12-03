package ru.mirea.kulikov.pr6;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public final class CollectionsDemo {
    public static void main(String[] args) {
        arrayList();
        linkedList();
        customList();
    }

    private static void arrayList() {
        ArrayList<String> states = new ArrayList<>(List.of("Германия", "Франция", "Испания"));
        states.add(1, "Италия");
        System.out.println("ArrayList, элемент 1: " + states.get(1));
        states.set(1, "Дания");
        System.out.println("Есть Франция: " + states.contains("Франция"));
        states.remove("Германия");
        states.remove(1);
        System.out.printf("ArrayList (%d): %s%n", states.size(), Arrays.toString(states.toArray()));
    }

    private static void linkedList() {
        LinkedList<String> queue = new LinkedList<>(List.of("Франция", "Германия"));
        queue.addFirst("Испания");
        queue.offerLast("Италия");
        queue.add(1, "Дания");
        queue.set(2, "Австрия");
        System.out.printf("LinkedList, начало: %s, конец: %s, есть Дания: %s%n",
                queue.peekFirst(), queue.peekLast(), queue.contains("Дания"));
        System.out.printf("Снято с концов: %s, %s%n", queue.pollFirst(), queue.pollLast());
        queue.remove("Германия");
        System.out.printf("LinkedList (%d): %s%n", queue.size(), queue);
    }

    private static void customList() {
        DynamicArrayList<String> list = new DynamicArrayList<>(0);
        list.addAll(List.of("A", "B", "C", "D"));
        list.add(1, "X");
        list.set(2, "Y");
        list.remove("C");
        System.out.println("Свой список: " + list);
        System.out.println("Есть Y: " + list.contains("Y"));
        list.subList(1, 3).clear();
        list.trimToSize();
        System.out.println("После удаления диапазона: " + list);
    }
}

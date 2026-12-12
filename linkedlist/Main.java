package ru.itis.inf601.lab1_13.linkedlist;

import ru.itis.inf601.lab1_13.EmptyListException;

import java.util.InputMismatchException;

public class Main {
    public static void main() {

        System.out.println();

        try {
            System.out.println("Удаление элемента из пустого списка, проверка исключений метода pop");
            int[] b = {};
            LinkedListImpl list = new LinkedListImpl(b);

            list.pop();

        } catch(EmptyListException e) {
            System.out.println(e.getMessage());
        }

        System.out.println();

        try {
            System.out.println("Добавление элемента за пределы списка, проверка исключений метода add");
            int[] b = {1,2};
            LinkedListImpl list = new LinkedListImpl(b);

            list.add(3,3);

        } catch(IndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
        } catch(EmptyListException e) {
            System.out.println(e.getMessage());
        }

        System.out.println();

        try {
            System.out.println("Возвращение значения элемента в пустом списке, проверка исключений метода get");
            int[] b = {};
            LinkedListImpl list = new LinkedListImpl(b);

            list.get(52);

        } catch(IndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
        } catch(EmptyListException e) {
            System.out.println(e.getMessage());
        }

        System.out.println();

        try {
            System.out.println("Удаление элемента за пределами списка, проверка исключений метода delete");
            int[] b = {1,2};
            LinkedListImpl list = new LinkedListImpl(b);

            list.delete(3);

        } catch(IndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
        } catch(EmptyListException e) {
            System.out.println(e.getMessage());
        }

        /*LinkedListImpl list = new LinkedListImpl();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }

        System.out.println();

        list.delete(3);

        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }

        System.out.println();

        list.add(4,3);

        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }

        System.out.println();

        list.add(6);

        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }

        System.out.println();

        System.out.println(list.get(3));

        System.out.println();

        System.out.println((list.size()));



        /*current = node1;
        while(current.getNext() != null) {
            current = current.getNext();
        }
        Node newNode = new Node(5);
        current.setNext(newNode);

        current = node1;
        while(current != null) {
            System.out.println(current);
            current = current.getNext();*/
    }
}

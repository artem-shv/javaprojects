package ru.itis.inf601.lab1_13.linkedlist;

import ru.itis.inf601.lab1_13.EmptyListException;

public class LinkedListImpl implements ILinkedList {
    private Node first;
    private int size;

    public LinkedListImpl() {
        first = null;
        size = 0;
    }

    public LinkedListImpl(int[] a) {
        if (a != null && a.length > 0) {
            size = a.length;
            first = new Node(a[0]);
            Node current = first;
            for (int i = 1; i < a.length; i++) {
                current.setNext(new Node(a[i]));
                current = current.getNext();
            }
        }
    }

    @Override
    public void add(int value) {
        Node current = first;
        if (size == 0) {
            first = new Node(value);
            size++;
        }
        else {
            for (int i = 0; i < size - 1; i++) {
                current = current.getNext();
            }
            current.setNext(new Node(value));
            size++;
        }
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public int get(int position) {
        if (size == 0) {
            throw new EmptyListException("Операция невозможна: список пустой");
        }
        if (position < 0 || position > size() - 1) {
            throw new IndexOutOfBoundsException("Операция невозможна: вышли за пределы списка");
        }
        Node current = first;
        for (int i = 0; i < position; i++) {
            current = current.getNext();
        }
        return current.getValue();
    }

    @Override
    public void add(int value, int position) {
        if (size == 0) {
            first = new Node(value);
            size++;
            return;
        }
        if (position < 0 || position > size() - 1) {
            throw new IndexOutOfBoundsException("Операция невозможна: вышли за пределы списка");
        }
        if (position == 0) {
            Node newNode = new Node(value);
            newNode.setNext(first);
            first = newNode;
            size++;
            return;
        }
        Node current = first;
        for (int i = 0; i < position - 1; i++) {
            current = current.getNext();
        }
        Node newNode = new Node(value);
        newNode.setNext(current.getNext());
        current.setNext(newNode);
        size++;
    }

    @Override
    public void delete(int position) {
        if (size == 0) {
            throw new EmptyListException("Операция невозможна: список пустой");
        }
        if (position < 0 || position > size() - 1) {
            throw new IndexOutOfBoundsException("Операция невозможна: вышли за пределы списка");
        }
        if (position == 0) {
            first = first.getNext();
            size--;
            return;
        }
        if (position == size() - 1) {
            Node current = first;
            for (int i = 1; i < size - 1; i++) {
                current = current.getNext();
            }
            current.setNext(null);
            size--;
            return;
        }
        Node current = first;
        for (int i = 0; i < position - 1; i++) {
            current = current.getNext();
        }
        current.setNext(current.getNext().getNext());
        size--;
    }

    @Override
    public int pop() {
        if (size == 0) {
            throw new EmptyListException("Операция невозможна: список пустой");
        }
        int temp = get(size() - 1);
        delete(size() - 1);
        return temp;
    }
}

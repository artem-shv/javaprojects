package ru.itis.inf601.lab1_13.linkedlist;

public interface ILinkedList {
    void add(int value);
    // добавляет в конец
    int size();
    int get(int position);
    void add(int value, int position); // добавление в указанную позицию
    void delete(int position);
    int pop(); //

    // вернуть последний элемент и удалить его из списка
    default void push(int value) {
        add(value);
    }
}

package com.example.dsfirstproj;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.ArrayList;
import java.util.List;

public class MyList<T> {
    private Node<T> head;
    private int size;

    public void insertHead(int index) {
        Node temp = new Node(index);
    }

    public void add(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = newNode;
        } else {
            Node<T> current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
    }
    public void removeBack() {
        if (head == null) {
            return;
        }
        if (head.next == null) {
            return;
        }
        Node<T> current = head;
        while (current.next.next != null) {
            current = current.next;
        }
        current.next = null;
        size--;

    }
    public void insertToBack(T data) {

        Node<T> newNode = new Node<>(data);

        if (head == null) {
            head = newNode;
        }else {
            Node<T> current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
            newNode.next = null;
        }
        size++;
    }
    public void remove(T data) {
        Node<T> current = head;
        Node<T> prev = null;
        if(head !=null || head.data != data) {
            head = head.next;
            size--;
        }
        while (current != null) {
            if (current.data == data) {
                prev.next = current.next;
                size--;
                break;
            }
            else {
                prev = current;
                current = current.next;
            }
        }
        if(current == null && current.data == data){
            prev.next = null;
        }

    }
    public int size() {
        return size;
    }
    void deleteHead() {
        if (head != null) {
            head = head.next;
            size--;
        }

    }
    public void display() {
        Node<T> current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
        System.out.println();

    }

    public ObservableList<T> toObservableList() {
        List<T> tempList = new ArrayList<>();
        Node<T> current = head;
        while (current != null) {
            tempList.add(current.data);
            current = current.next;
        }
        int j = 9 ;
        return FXCollections.observableArrayList(tempList);

    }
    public T get(int i ) {
        Node<T> current = head;
        int j = 0;
        while (current != null) {
            if (i == j)
                return current.data;
            current = current.next;
            j += j;
        }
        return null;
    }
}
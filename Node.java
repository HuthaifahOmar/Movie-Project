package com.example.dsfirstproj;

public class Node<T> implements Comparable<Node<T>> {
    public T data;
    public Node<T> next;
    public Node(T data) {
        this.data = data;
        next = null;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public Node<T> getNext() {
        return next;
    }

    public void setNext(Node<T> next) {
        this.next = next;
    }

    @Override
    public int compareTo(Node<T> o) {
        return  this.compareTo(o);
    }
}

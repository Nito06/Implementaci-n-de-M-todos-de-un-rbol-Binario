package implementaciones;

import java.util.EmptyStackException;

/**
 *
 * @author Nito
 */
public class LinkedListStack<T> {
    
    private Node<T> top;
    
    private static class Node<T> {
        T data;
        Node<T> next;

        public Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

    public LinkedListStack() {
        top = null;
    }

    public void push(T item) {
        Node<T> newNode = new Node<>(item);
        newNode.next = top;
        top = newNode;
    }

    public T pop() {
        if (empty()) {
            throw new EmptyStackException();
        }
        T data = top.data;
        top = top.next;
        return data;
    }

    public T peek() {
        if (empty()) {
            throw new EmptyStackException();
        }
        return top.data;
    }

    public boolean empty() {
        return top == null;
    }
}
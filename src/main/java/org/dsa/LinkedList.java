package org.dsa;

public class LinkedList {

    private static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }

    private Node head;
    private int size;

    public LinkedList(){
        head = null;
        size = 0;
    }

    public void insertAtBeginning(int data){
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
        size++;
    }

    public void insertAtEnd(int data){
        Node newNode = new Node(data);

        if(head == null){
            head = newNode;
        }
        else{
            Node current = head;
            while(current.next != null){
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }

    public void insertAtPosition(int data, int position){
        if(position < 0 || position > size){
            System.out.println("Position out of range");
            return;
        }

        if(position == 0){
            insertAtBeginning(data);
            return;
        }

        Node newNode = new Node(data);
        Node current = head;

        for(int i = 0; i < position - 1; i++){
            current = current.next;
        }

        newNode.next = current.next;
        current.next = newNode;
        size++;
    }

    public void delete(int value){
        if(head == null){
            System.out.println("List is empty");
            return;
        }

        if(head.next == null && head.data == value){
            head = null;
            size--;
            return;
        }

        Node prev = head;
        Node current = head.next;

        while(current.next != null){
            if(current.data == value){
                prev.next = current.next;
                size--;
                return;
            }
        }

        System.out.println("Value not found");
    }

    public int search(int value){
        if(head == null){
            System.out.println("List is empty");
        }

        int index = 0;

        Node current = head;
        if(head.data == value){
            return index;
        }
        else{
            while(current.next != null){
                if(current.data == value){
                    return index;
                }
                index++;
                current = current.next;
            }
        }

        return -1;
    }

    public void traverse(){
        if(head == null){
            System.out.println("List is empty");
            return;
        }

        Node current = head;

        while(current.next != null){
            System.out.print(current.data + " -> ");
            current = current.next;
        }

        System.out.println(current.data + " -> null");

    }
}

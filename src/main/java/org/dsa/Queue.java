package org.dsa;

public class Queue {
    private int[] queue;
    private int front;
    private int rear;
    private int size;
    private int capacity;

    public Queue(int capacity){
        this.capacity = capacity;
        queue = new int[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }

    public void enqueue(int value){
        if(size == capacity){
            System.out.println("Queue is full");
            return;
        }
        queue[++rear] = value;
        size++;
    }

    public int dequeue(){
        if(size == 0){
            System.out.println("Queue is empty");
            return -1;
        }
        int value = queue[front++];
        size--;
        return value;
    }

    public int peek(){
        if(size == 0){
            System.out.println("Queue is empty");
            return -1;
        }
        return queue[front];
    }

    public boolean isEmpty(){
        return size == 0;
    }

    public boolean isFull(){
        return size == capacity;
    }

    public void traverse(){
        if(size == 0){
            System.out.println("Queue is empty");
            return;
        }

        for(int i = front; i < rear; i++){
            System.out.print(queue[i] + " ");
        }
    }

}

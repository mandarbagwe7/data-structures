package org.dsa;

public class CircularQueue {
    private int[] queue;
    private int front;
    private int rear;
    private int size;
    private int capacity;

    public CircularQueue(int capacity){
        this.capacity = capacity;
        queue = new int[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }

    public void enqueue(int data){
        if(size == capacity){
            System.out.println("Queue is full");
            return;
        }

        rear = (rear + 1) % capacity;
        queue[rear] = data;
        size++;
    }

    public int dequeue(){
        if(size == 0){
            System.out.println("Queue is empty");
            return -1;
        }

        front = (front + 1) % capacity;
        size--;
        return queue[front];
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

        for(int i = 0; i < size; i++){
            System.out.print(queue[(front + i) % capacity] + " ");
        }
    }
}

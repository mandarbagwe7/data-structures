package org.dsa;

public class Array {

    private int[] array;
    private int size;

    public Array(int capacity) {
        array = new int[capacity];
        size = 0;
    }

    public int access(int index){
        if( index < 0 || index >= size){
            return -1;
        }
        return array[index];
    }

    public int search(int value){
        for (int i = 0; i < size; i++){
            if(array[i] == value){
                return i;
            }
        }
        return -1;
    }

    public void insert(int value){
        if (size == array.length){
            System.out.println("Array is full");
            return;
        }

        array[size] = value;
        size++;
    }

    public void insert(int value, int index){
        if(index < 0 || index > size){
            System.out.println("Invalid index");
            return;
        }

        if (size == array.length){
            System.out.println("Array is full");
            return;
        }

        for(int i = size - 1; i >= index; i--){
            array[i + 1] = array[i];
        }

        array[index] = value;
        size++;
    }

    public void delete(int value){
        var index = search(value);
        if (index == -1){
            System.out.println("Element not found");
            return;
        }

        for (int i = index; i < size - 1; i++){
            array[i] = array[i + 1];
        }

        size--;
        array[size] = 0;

    }

    public void traverse(){
        System.out.println("\nArray elements:");
        for (int i = 0; i < size; i++) {
            System.out.print(array[i] + " ");
        }
    }
}

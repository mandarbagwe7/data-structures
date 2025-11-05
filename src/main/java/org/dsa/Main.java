package org.dsa;

public class Main {
    public static void main(String[] args) {
//        var arr = new Array(5);
//        arr.insert(10);
//        arr.insert(20);
//        arr.insert(30);
//        arr.traverse();        // 10 20 30
//
//        arr.insert(25, 1);
//        arr.traverse();        // 10 25 20 30
//
//        arr.delete(20);
//        arr.traverse();        // 10 25 30
//
//        System.out.println();
//        System.out.println("Access index 1: " + arr.access(1)); // 25
//        System.out.println("Search 30: " + arr.search(30));     // 2

// --------------------------------------------------------------------

//        Stack st = new Stack(5);
//
//        st.push(10);
//        st.push(20);
//        st.push(30);
//        st.traverse();          // 30 20 10
//
//        System.out.println("Top: " + st.peek()); // 30
//        System.out.println("Popped: " + st.pop()); // 30
//        st.traverse();          // 20 10

// --------------------------------------------------------------------

//        Queue q = new Queue(5);
//        q.enqueue(10);
//        q.enqueue(20);
//        q.enqueue(30);
//        q.traverse(); // 10 20 30
//
//        System.out.println("\nDequeued: " + q.dequeue()); // 10
//        q.traverse(); // 20 30
//
//        System.out.println("\nFront: " + q.peek()); // 20

// --------------------------------------------------------------------

//        CircularQueue q = new CircularQueue(5);
//        q.enqueue(10);
//        q.enqueue(20);
//        q.enqueue(30);
//        q.traverse(); // 10 20 30
//
//        System.out.println("\nDequeued: " + q.dequeue()); // 10
//        q.traverse(); // 20 30
//
//        System.out.println("\nFront: " + q.peek()); // 20

// --------------------------------------------------------------------

//        LinkedList list = new LinkedList();
//
//        list.insertAtEnd(10);
//        list.insertAtEnd(20);
//        list.insertAtEnd(30);
//        list.traverse(); // 10 -> 20 -> 30 -> null
//
//        list.insertAtBeginning(5);
//        list.traverse(); // 5 -> 10 -> 20 -> 30 -> null
//
//        list.insertAtPosition(15, 2);
//        list.traverse(); // 5 -> 10 -> 15 -> 20 -> 30 -> null
//
//        System.out.println("Index of 20: " + list.search(20)); // 3
//
//        list.delete(10);
//        list.traverse(); // 5 -> 15 -> 20 -> 30 -> null

// --------------------------------------------------------------------------

//        int[] arr = {5, 1, 4, 2, 8};
//        BubbleSort.sort(arr);
//        for (int x : arr) System.out.print(x + " ");

// --------------------------------------------------------------------------

//        int[] arr = {64, 25, 12, 22, 11};
//        SelectionSort.sort(arr);
//        for (int x : arr) System.out.print(x + " ");

// ---------------------------------------------------------------------------

//        int[] arr = {9, 5, 1, 4, 3};
//        InsertionSort.sort(arr);
//        for (int x : arr) System.out.print(x + " ");

// ----------------------------------------------------------------------------

//        int[] arr = {6, 3, 9, 5, 2, 8};
//        System.out.println("Before sorting:");
//        for (int n : arr) System.out.print(n + " ");
//
//        MergeSort.sort(arr, 0, arr.length - 1);
//
//        System.out.println("\nAfter sorting:");
//        for (int n : arr) System.out.print(n + " ");

// -----------------------------------------------------------------------------

//        int[] arr = {6, 3, 10, 5, 2, 8};
//        System.out.println("Before sorting:");
//        for (int n : arr) System.out.print(n + " ");
//
//        QuickSort.sort(arr, 0, arr.length - 1);
//
//        System.out.println("\nAfter sorting:");
//        for (int n : arr) System.out.print(n + " ");

// --------------------------------------------------------------------------------

//        int[] arr = {1, 3, 5, 7, 9, 11, 13};
//        int target = 11;
//
//        int result = BinarySearch.search(arr, target);
//
//        if (result == -1)
//            System.out.println("Element not found!");
//        else
//            System.out.println("Element found at index: " + result);

// ----------------------------------------------------------------------------------

        int[] arr = {2, 4, 6, 8, 10, 12, 14, 16};
        int target = 10;

        int result = BinarySearch.recursiveSearch(arr, 0, arr.length - 1, target);

        if (result == -1)
            System.out.println("Element not found!");
        else
            System.out.println("Element found at index: " + result);

    }
}
package org.dsa;

public class BinarySearch {
    public static int search(int[] arr,int key){
        int low = 0;
        int high = arr.length - 1;

        while(low <= high){
            int mid = low + (high - low) / 2;
            if(arr[mid] == key){
                return mid;
            }
            else if(arr[mid] < key){
                low = mid + 1;
            }
            else if(arr[mid] > key){
                high = mid - 1;
            }
        }

        return -1;
    }

    public static int recursiveSearch(int[] arr, int left, int right, int key){
        if(left > right){
            return -1;
        }

        int mid = left + (right - left) / 2;

        if(arr[mid] == key){
            return mid;
        }
        else if(arr[mid] < key){
            return recursiveSearch(arr, mid + 1, right, key);
        }
        else{
            return recursiveSearch(arr, left, mid - 1, key);
        }
    }
}

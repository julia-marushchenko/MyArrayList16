/**
 *  Task to remove odd numbers from ArrayList.
 */

package com.myarrays;

import java.util.ArrayList;
import java.util.List;

// Main class.
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Creating an ArrayList.
        ArrayList<Integer> myList = new ArrayList<>(){
            {
                add(5);
                add(9);
                add(4);
                add(3);
                add(10);
                add(11);
                add(8);
                add(12);
            }
        };

        // Printing the original myList to console.
        System.out.println(myList);

        // Calling method removeOdd(ArrayList<Integer> list).
        removeOdd(myList);

        // Printing myList after modification to console.
        System.out.print(myList);
    }

    public static void removeOdd(ArrayList<Integer> list) {

        // Iterating through the list.
        for (int index = 0; index < list.size(); index++) {

            // Condition.
            if(list.get(index) % 2 != 0) {

                // Deleting the element.
                list.remove(index);

            }
        }
    }
}

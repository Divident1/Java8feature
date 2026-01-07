package Sorting;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class CollectionSort {
    
    public static void main(String[] args) {
        
        ArrayList<Integer> li= new ArrayList<Integer>();

        li.add(40);
        li.add(30);
        li.add(40);
        li.add(20);

        Collections.sort(li);
        System.out.println(li);
    }
}

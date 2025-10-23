package Comparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;


class MyComparable implements Comparator<Integer>{


    @Override
    public int compare(Integer o1, Integer o2) {
       
          if(o1> o2)
        {
            return 1;
        }
        else if(o1< o2)
        {
            return -1;
        }
        else {
            return 0;
        }
    }


}

public class NumberSorting {
    public static void main(String[] args) {
        
        List<Integer> li= new ArrayList<Integer>();

        li.add(10);
        li.add(50);
        li.add(20);
        li.add(30);
        Collections.sort(li, new MyComparable());
        System.out.println(li);
    }
    
}

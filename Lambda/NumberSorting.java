package Lambda;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;




public class NumberSorting {
    public static void main(String[] args) {
        
        List<Integer> li= new ArrayList<Integer>();

        li.add(10);
        li.add(51);
        li.add(20);
        li.add(30);

        Comparator<Integer> com= (T1,T2)-> T1>T2?1 :T1<T2?-1:0;
        Collections.sort(li, com);
        System.out.println(li);


        List<Integer> a= li.stream().filter(ele-> ele>20 ).collect(Collectors.toList());
        System.out.println(a);
    }
    
}

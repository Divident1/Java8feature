package FuntionInterfaceMethod.Predicate;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class NameStartWitha {
    public static void main(String[] args) {
        


        List<String> list= new ArrayList<String>();
        list.add("Gotam");
        list.add("Rishabh");
        list.add("Sudhanshu");
        list.add("Anshika");


        for (String string : list) {


            Predicate<String> isStartwithA= n-> n.startsWith("A");

            for (String string2 : list) {

                if(isStartwithA.test(string2))
                {
                    System.out.println(string2);
                }
                
            }
        }


        




    }
}

package Stream;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class Mobile {
    
    String productId;
    double Moblieprice;
    String Model;
    public Mobile(String productId, double moblieprice, String model) {
        this.productId = productId;
        Moblieprice = moblieprice;
        Model = model;
    }
    @Override
    public String toString() {
        return "Mobile [productId=" + productId + ", Moblieprice=" + Moblieprice + ", Model=" + Model + "]";
    }

}

 
class MobileDevie{
    public static void main(String[] args) {
        
        List<Mobile> li= new ArrayList<Mobile>();

        li.add(new Mobile("1",234.2,"Iphone Xr"));
        li.add(new Mobile("2",235.2,"Samsung Xr"));
        li.add(new Mobile("1",224.2,"Realme Xr"));
        // System.out.println(li);


      Stream<Mobile> str=  li.stream().filter(ele-> ele.Moblieprice >225.0);
      str.forEach(product-> System.out.println(product.productId+" "+product.Model));

    }
}

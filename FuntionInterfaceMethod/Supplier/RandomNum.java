package FuntionInterfaceMethod.Supplier;

import java.util.function.Supplier;

public class RandomNum {
    public static void main(String[] args) {
        


        Supplier<String> str= ()->{
            String otp="";
            for(int i=0;i<6;i++)
            {
                otp +=(int)(Math.random()*10);
            }
            return otp;
        };
        System.out.println("1st Otp is :"+str.get());
        System.out.println("2nd Otp is :"+str.get());
    }
}

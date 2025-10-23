package Optional;


import java.util.Optional;

public class ofNullable {

    public static String getName(){
        return "Gotam";
    }
    public static void main(String[] args) {
        Optional<String> ok= Optional.ofNullable(getName());

        System.out.println(ok.orElse("Default name"));
    }

}

package WrapperClass;

public class WrapperClassDemo {

    public static void main(String[] args) {

        int i = 5;
        System.out.println("i="+i);

        Integer ii = i; // auto boxing / auto wrapping
        System.out.println("ii="+ii);

        int a = ii.intValue(); // unboxing / unwrapping

        int a1 = ii; //  auto unboxing / auto unwrapping

    }
}

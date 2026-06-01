package staticNFinal.myPack;

import staticNFinal.Student2;

import static staticNFinal.Student2.*;

public class DemoClass {

    public static void main(String[] args) {
        Student2 ob = new Student2();

        ob.staticMethod1();
        Student2.staticMethod1();

        staticMethod1();
        college = "xyz";
        staticMethod2();
    }
}

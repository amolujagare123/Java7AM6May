package CollectionsDemo.StackDemo;

import java.util.Stack;

public class StackDemo {

    public static void main(String[] args) {

        Stack<String> s = new Stack<>();
        s.push("amol");
        s.push("Ravi");
        s.push("Vipin");
        s.push("Sagar");
        s.push("Vaishali");
        s.push("Ruhi");

        System.out.println(s);
        System.out.println(s.pop());
        System.out.println(s);

        System.out.println(s.pop());
        System.out.println(s);
    }
}

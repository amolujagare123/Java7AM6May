package Inheritance;

public abstract class AbstractClass {

    abstract void run();
    abstract void start();

    void display()
    {
        System.out.println("display");
    }

   /* public static void main(String[] args) {
        AbstractClass ob = new AbstractClass();
    }*/
}

class ChildAbstract extends AbstractClass
{
    void run()
    {
        System.out.println("run");
    }

    void start()
    {
        System.out.println("start");
    }

    public static void main(String[] args) {

        AbstractClass ob = new ChildAbstract(); // upcasting

        ob.run();
        ob.start();
        ob.display();
    }
}

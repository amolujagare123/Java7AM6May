package Inheritance;

public class Addition {

    int a;
    int b;

    void add(){

        int c ;
        c = a + b;
        System.out.println(c);
    }


    void add(int x){

        int c ;
        c = x + b;
        System.out.println(c);
    }

    void add(int x,int y){

        int c ;
        c = x + y;
        System.out.println(c);
    }

    void add(double x,double y){

        double c ;
        c = x + y;
        System.out.println(c);
    }

    void add(String x,String y){

        String c ;
        c = x + y;
        System.out.println(c);
    }

    public static void main(String[] args) {

        Addition ob = new Addition();
        ob.add();
        ob.add(10);
        ob.add(12,34);
        ob.add(12.45,34.67);
        ob.add("text1","text2");
    }

}

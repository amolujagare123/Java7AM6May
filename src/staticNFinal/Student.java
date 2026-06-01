package staticNFinal;

public class Student {

    int rno;
    String name;
    static String college = "ITS";

    void display()
    {
        System.out.println("rno="+rno);
        System.out.println("name="+name);
        System.out.println("college="+college);
    }

    public static void main(String[] args) {

        Student s1 = new Student();
        Student s2 = new Student();
        Student s3 = new Student();


        s1.rno = 1;
        s1.name = "Aishwariya";

        s2.rno = 2;
        s2.name = "Ravisankar";

        s3.rno = 3;
        s3.name = "Anirudha";

        s2.college= "PICT";

        Student.college = "Pune college";

        s1.display(); // PICT
        s2.display(); // PICT
        s3.display(); // PICT


    }

}

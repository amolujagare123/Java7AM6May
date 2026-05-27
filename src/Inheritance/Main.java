package Inheritance;

class Showroom
{
    void channels()
    {
        System.out.println("Showroom Channels Feature");
    }

    void volumecontrol()
    {
        System.out.println("Showroom Volume Control Feature");
    }

    void settings()
    {
        System.out.println("Showroom Settings Feature");
    }
}

class Onida extends Showroom
{
    void channels()
    {
        System.out.println("Onida TV Channels Feature");
    }

    void volumecontrol()
    {
        System.out.println("Onida TV Volume Control Feature");
    }

    void settings()
    {
        System.out.println("Onida TV Settings Feature");
    }
}

class Samsung extends Showroom
{
    void channels()
    {
        System.out.println("Samsung TV Channels Feature");
    }

    void volumecontrol()
    {
        System.out.println("Samsung TV Volume Control Feature");
    }

    void settings()
    {
        System.out.println("Samsung TV Settings Feature");
    }
}

class LG extends Showroom
{
    void channels()
    {
        System.out.println("LG TV Channels Feature");
    }

    void volumecontrol()
    {
        System.out.println("LG TV Volume Control Feature");
    }

    void settings()
    {
        System.out.println("LG TV Settings Feature");
    }
}

public class Main
{
    public static void main(String[] args)
    {
       Showroom ob = new LG();
       ob.channels();
    }
}

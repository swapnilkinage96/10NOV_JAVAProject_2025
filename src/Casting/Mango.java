package Casting;

public class Mango extends Fruits {
public int x=4000;
@Override
    public void tast() {
        System.out.println("Sour and sweet");
    }

    public void color() {
        System.out.println("yellow");
    }

    public static void main(String[] args) {

        Fruits f = new Mango();
        {//upcasting
            System.out.println("Mango class");
            f.tast();
            System.out.println(f.x);
        }
        Mango m= (Mango) f;{ //down casting
            System.out.println("Downcasting");
            m.color();
            System.out.println(m.x);
            m.tast();

        }
    }

}

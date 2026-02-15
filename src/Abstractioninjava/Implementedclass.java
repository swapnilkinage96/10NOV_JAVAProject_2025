package Abstractioninjava;

public class Implementedclass extends Abstractclass{
    public Implementedclass(int a) {
        super(a);
        System.out.println(a);
    }


    @Override
    public void ab() {
        System.out.println("Abstract class implemented method");

    }

    public static void main(String[] args) {
        Implementedclass IM=new Implementedclass(2022);{
            IM.b1();
            IM.ab();
            IM.b3();

        }
    }
}

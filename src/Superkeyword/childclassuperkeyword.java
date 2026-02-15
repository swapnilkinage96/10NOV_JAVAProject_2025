package Superkeyword;

public class childclassuperkeyword extends Parentclasssuperkeyword {

    public  childclassuperkeyword(int x){
    super(900);

}
    public  childclassuperkeyword(int x,int y){
        super(99,5);

    }
    public void m1(){
        System.out.println("m1" );
        System.out.println(super.x);
    }


    public static void main(String[] args) {
        childclassuperkeyword c=new childclassuperkeyword(200);{
            childclassuperkeyword c1=new childclassuperkeyword(200,88);
            System.out.println("object of child class");
            c.m1();
            c.m4();

            System.out.println("heeeee");

        }
    }
}

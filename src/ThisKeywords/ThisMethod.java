package ThisKeywords;

public class ThisMethod {
    //when we having chaining between the method
    public void m1(){
        System.out.println("m1");
        this.m2();
       // m1();
    }
    public void m2(){
        System.out.println("m2");
        this.m3();
    }
    public void m3(){
        System.out.println("m3");
    }
    public static void main(String[] args) {
        ThisMethod v=new ThisMethod();{
            v.m1();

        }
    }
}

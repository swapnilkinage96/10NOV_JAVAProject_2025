package Interface;

public interface x1 {

    void abm();
   default void ab(){
       System.out.println("Default method in interface x1");
   }

    static  void s1(){
        System.out.println("static method in interface x1");
    }

private  void pmethod(){
    System.out.println("private method interface x1");
}

    public static void main(String[] args) {
        System.out.println("main method in interface x1");
    }
}

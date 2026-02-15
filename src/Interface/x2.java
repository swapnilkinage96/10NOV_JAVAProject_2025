package Interface;

public interface x2 {

    void abm();
    default void ab(){
        System.out.println("Default method in interface x2");
    }
    static  void s1(){
        System.out.println("static method in interface x2");
    }
    private  void pmethod(){
        System.out.println("private method interface x2");
    }


}

package FinalKeyword;

public final class Finalvariable {
   final int x=33;
   final  static int yf=88;
    //when we want to restricted then we used the final keywords
    //it is used/apply with variable ,method,class
    //if we declare the variable as final then we cannot change the value
// we cannot change the static variable value when user added as final keywords

public Finalvariable(){
   // x=99;

}
    public static void main(String[] args) {
        Finalvariable F=new Finalvariable();
        {
            System.out.println(F.x);
            System.out.println(yf);
        }
    }
}

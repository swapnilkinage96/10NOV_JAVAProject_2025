package Abstractioninjava;

public abstract class Abstractclass {

    //1->if we decleare a class with abstract keyword that is know as abstract class
    //2_>abstract class we can achieve 0 to 100 abstraction
    //3->abstract class contain abstract method

//4->if we decleare the method with keyword that is know abstract method
    //5->abstract method does not have implemenation
//6->if your class declare as abstract class there is know need to abstract class
    //7->if your class have abstract method it is necessary declare the class as abstract
    //8->abstract class contain concerate method as well(means implementation)
    //9->abstract class contain static method as well
    //10->abstract class contains final method as well
    //11->AB class contain main method
    //12-->We cannot create a object of the abstract class
    //13-->we can call all abstract method from abstract class in implemented
//14.if we extends any abstract class then whatever abstarct method available in abstract class we have to provided implementation of abstract method
//we can declear the constructor in abstract class
int x;
    public  Abstractclass(int a){
x=a;
    }
    public abstract void ab();

    public void b1() {
        System.out.println(" not static method");
    }

    public static void b2() {
        System.out.println(" static method");
    }

    public final void b3() {
        System.out.println(" final  method");
    }

    public static void main(String[] args) {
//        Abstractclass AB=New Abstractclass();{
//
//        }
    }
}

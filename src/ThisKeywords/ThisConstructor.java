package ThisKeywords;

public class ThisConstructor {
    public ThisConstructor(){
        this(99);
        System.out.println("this is default construcotr with this keywords");
    }
    public ThisConstructor(int a){
          this(2,6);
        System.out.println("this is single construcotr with this keywords"+a);
    }
    public ThisConstructor(int a,int b){
        System.out.println("this is mulitple construcotr with this keywords"+ a*b);
    }

    public static void main(String[] args) {
        ThisConstructor n=new ThisConstructor();{

        }
    }
}

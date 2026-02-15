package ThisKeywords;

public class NeedofThisKeywords {
   // int data = 98;
    int jim =87;

    public NeedofThisKeywords(int jim) {
       this.jim=jim;
    }

//    public void NeedofThisKeywords(int data) {
//       this.data = data;
//
//    }

    public void show() {
      //  System.out.println(data);
        System.out.println(jim);
    }

    public static void main(String[] args) {
        NeedofThisKeywords vb = new NeedofThisKeywords(2);
        {
            vb.show();
        }
    }
}

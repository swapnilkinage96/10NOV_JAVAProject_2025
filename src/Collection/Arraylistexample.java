package Collection;

import java.util.ArrayList;
import java.util.Iterator;

public class Arraylistexample {

    //Array list contain insertion order as well
    //Array list contain duplicate value
    //Array list contain hetrogenous data
//null operation is possible

    public static void main(String[] args) {
        ArrayList ar = new ArrayList();
        {
            ar.add("Amul");
            ar.add("Amul");
            ar.add("govind");
            ar.add(null);
            ar.add(100);
            ar.add(false);
            ar.add(null);


            Iterator itr = ar.iterator();

            while (itr.hasNext()) ;
            {
                System.out.println(itr);

            }

        }

    }
}

package Oops.Inheritance.OverridingConcept;

public class childclass extends parentclass {



    @Override
    public void eduction() {

        System.out.println("I will be doctor");

    }

    public static void main(String[] args) {
        childclass c = new childclass();
        {
            c.eduction();
        }
    }
}

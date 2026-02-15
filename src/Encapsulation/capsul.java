package Encapsulation;

public class capsul {

    public static void main(String[] args) {

        Datahiding d = new Datahiding();
        System.out.println(d.getA());
        System.out.println(d.getS());


        writeonlymethod wo = new writeonlymethod();
        {
            wo.setCompany("IBM");
            wo.setAbc(500);
            System.out.println(wo.getCompany());
            System.out.println(wo.getAbc());
        }
    }
}

package Encapsulation;

public class writeonlymethod {

    private int abc;


    private String company;

    public void setAbc(int abc) {//setter method
        this.abc = abc;
    }
    public int getAbc() {
        return abc;
    }


    public void setCompany(String company) {//setter method
        this.company = company;
    }

    public String getCompany() {// getter method
        return company;
    }



}

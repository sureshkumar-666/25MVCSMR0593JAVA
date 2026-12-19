package week4;

class sureshdad1{
    void laddu(){
        System.out.println("sureshdad won");
    }

}
class suresh1 extends sureshdad1{

}

public class polymorphism {
    public static void main(String[] args) {
        sureshdad1 obj = new suresh1();
        obj.laddu();

    }
}

/*
sureshdad obj = new suresh();

 */

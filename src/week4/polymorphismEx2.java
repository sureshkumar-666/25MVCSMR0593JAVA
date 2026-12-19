package week4;

class hod {
    void event(){
        System.out.println("there is no event");
    }
}

class principal extends hod {
    void event(){
        System.out.println("event is granted");
    }

}

public class polymorphismEx2 {
    public static void main(String[] args) {
        hod obj = new principal();
        obj.event();


    }
}

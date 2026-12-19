package week4;

class Dad{
    void asset(){
        System.out.println("10000000");
    }

}

class Brother extends Dad{
    void asset(){
        System.out.println("1000000000000");
    }

}

class sister extends Dad{
    void asset(){
        System.out.println("No Asset");
    }

}

public class famlyasset {
    public static void main(String[] args) {
        Dad obj1 = new Dad();
        Brother obj2 = new Brother();
        sister obj3 = new sister();


        obj1.asset();
        obj2.asset();
        obj3.asset();

    }
}

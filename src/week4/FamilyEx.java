package week4;

class sureshdad{
    int height(){
        return 510;
    }
}

class suresh extends sureshdad {
    int height1() {
        return 6;

    }
}

public class FamilyEx {
    public static void main(String[] args) {
        suresh obj = new suresh();
        System.out.println(obj.height());
    }
}



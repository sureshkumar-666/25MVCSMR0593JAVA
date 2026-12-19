package week5;

class ammamma{

}

class amma extends ammamma{

}

class son extends amma{

}

public class InstanceofExample {
    public static void main(String[] args) {

        son obj = new son();

        System.out.println(obj instanceof son);
        System.out.println(obj instanceof ammamma);
        System.out.println(obj instanceof amma);

        ammamma obj1 = new amma();

        System.out.println(obj instanceof son);
        System.out.println(obj instanceof ammamma);
        System.out.println(obj instanceof amma);

        amma obj2 = new amma();
        System.out.println(obj instanceof son);
        System.out.println(obj instanceof ammamma);
        System.out.println(obj instanceof amma);


    }
}

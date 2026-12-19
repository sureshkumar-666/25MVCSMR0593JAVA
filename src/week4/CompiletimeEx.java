package week4;

class mat{
    int add(int a, int b){
        return a + b;
    }
    int add(int a, int b,int c){
        return a + b + c;
    }
}
public class CompiletimeEx {
    public static void main(String[] args) {

        mat obj =  new mat();
        System.out.println(obj.add(10,20,30));
        System.out.println(obj.add(30,40));
    }
}

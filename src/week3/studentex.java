package week3;

class student{
    int ID ;
    String Name;


    public student(int ID, String name) {
        this.ID = ID;
        Name = name;
    }

    void display(){
        System.out.println(ID);
        System.out.println(Name);

    }
}

public class studentex {
    public static void main(String[] args) {

        student obj = new student(25,"Ram");
        obj.display();

    }
}

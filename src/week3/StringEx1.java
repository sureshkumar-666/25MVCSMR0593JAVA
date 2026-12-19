package week3;

public class StringEx1 {
    public static void main(String[] args) {
        String a = new String("sai");
        String b = new String("sai");
        System.out.println(a.equals(b));
        System.out.println(a==b);
    }
}

/*

string is immutable, it creates new object

2 ways to create object
1) string literal - scp
2) new keyword - heap

== check address reference
.equals checks content value

when string created with new keyword it has 2 things
1) first it check whether the name is present in scp or not if not it will create name in scp then it will create in heap
2) creates string in heap
3) has some connection with scp

.inter() -> gives refernce of scp address

*/

package Week4;

class Mat {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}

public class PolymorphismEx {
    public static void main(String[] args) {
        Mat obj = new Mat();
        System.out.println(obj.add(10, 20));
        System.out.println(obj.add(10, 20, 30));

    }
}
/*
Polymorphism - 2 types

compilation Polymorphism (method overloading)
Runtime Polymorphism (method overriding)

compilation Polymorphism (method overloading)
---------------------------

same class
Method name should be same
return type should be same
no of parameter should be different
--------------------------------------------------------------------
Runtime Polymorphism (method overriding)
---------------------------

Multiple classes
Method name should be same
return type should be same
no of parameter should be same
---------------------------------
 */

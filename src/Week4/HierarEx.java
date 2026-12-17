package Week4;
class Mom{
    int height(){
        return 5;
    }
//    void type(){
//        System.out.println("Aggressive type");
//    }
    String type(){
        return "Aggressive type";
    }
}
class Sister extends Mom{

}
class Brother extends Mom{
    int height(){
        return 6;
    }

}

public class HierarEx {
    public static void main(String[] args) {
        Sister obj=new Sister();
        System.out.println(obj.height());
//        obj.type();
        System.out.println(obj.type());

        Brother obj1=new Brother();
        System.out.println(obj1.height());
    }
}

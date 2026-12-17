package Week4;

class Ammama{
    void chubby(){
        System.out.println("So cute");
    }
}
class Amma extends Ammama{

}
class Daughter extends Amma{
    void engineer(){
        System.out.println("Iam engineer");
    }
}

public class FamilyEx {
    public static void main(String[] args) {
//        Daughter obj=new Daughter();
//        obj.chubby();
//        obj.engineer();
        Ammama obj=new Ammama();
        obj.chubby();
    }
}
/*
this is an example of Multilevel inheritance
 */
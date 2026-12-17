package week5;

class MeghDAD{
    void laddu(){
        System.out.println("MeghDad Won");
    }
}
class Megh extends MeghDAD{
    void laddu(){
        System.out.println("Megh won");
    }
    void jumka(){
        System.out.println("lakme jumka");
    }
}
public class Runtime_PolyEx {
    public static void main(String[] args) {
//        MeghDAD obj1=new MeghDAD();
//        Megh obj2=new Megh();

        MeghDAD obj = new Megh();
        obj.laddu();
//        obj2.jumka();
    }
}

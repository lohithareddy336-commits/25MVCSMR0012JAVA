package week5;

class Sherni{

    void eatingGame(){
        System.out.println("Sherni won");
    }

}
class puliBidda extends Sherni{
    void eatingGame(){
        System.out.println("PuliBidda won");
    }

}
class pulichinnaBidda extends puliBidda{
    void eatingGame(){
        System.out.println("PuliBidda won");
    }

    void ludoGame(){
        System.out.println("pulichinnabidda won in ludo game");
    }
}

public class TigerFamily {
    public static void main(String[] args) {
        Sherni obj=new pulichinnaBidda();
        obj.eatingGame();
        pulichinnaBidda obj1=new pulichinnaBidda();
        obj1.ludoGame();
    }
}

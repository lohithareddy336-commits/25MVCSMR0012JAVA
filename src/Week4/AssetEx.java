package Week4;

class King{
    int asset(){
        return 500000;
    }
}
class Princess extends King{
    int asset(){
        return 600000;
    }
}

public class AssetEx {
    public static void main(String[] args) {
        King obj=new King();
        System.out.println(obj.asset());

        Princess obj1= new Princess();
        System.out.println(obj1.asset());
    }
}
/*
Asset means Astuluu(properties)
 */

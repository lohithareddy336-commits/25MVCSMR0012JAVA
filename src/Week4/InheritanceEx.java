package Week4;

class Dad{
    int height(){
        return 6;
    }
}
class Me extends Dad{
    int height(){
        return 7;
    }
}
public class InheritanceEx {
    public static void main(String[] args) {
        Me obj=new Me();
        obj.height();
        System.out.println(obj.height());
    }
}
/*
Acquiring properties & methods from 1 class to another class

total 5

-> single
-> multilevel
-> hierarchical

java doesn't support Multiple & hybrid
 */

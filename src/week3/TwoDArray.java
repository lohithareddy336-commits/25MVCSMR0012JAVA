package week3;

public class TwoDArray {
    public static void main(String[] args) {
        int[][] arr={
                {1,2},{3,4}
        };
        for(int[] i: arr){
            for(int j:i){
                System.out.print(j);
            }
            System.out.println();
        }
    }
}

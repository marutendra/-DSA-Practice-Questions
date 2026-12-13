package Method_and_Recursion;

public class Calculate_factorial_using_recursion {
    static int recursion_Sum(int end){
        if(end>0){
            return end*recursion_Sum(end-1);
        }
        else{
            return 1;
        }
    }

    public static void main(String[] args) {
        System.out.println(recursion_Sum(5));
    }

}

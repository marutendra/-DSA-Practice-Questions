package Method_and_Recursion;

public class Sum_of_the_number_between_a_range {
    static int rangeSum(int start, int end){
        if(start<=end) {
            return start + rangeSum(start + 1, end);
        }else{
            return 0;
        }
    }

    public static void main(String[] args) {
        System.out.println(rangeSum(5,10));
    }
}

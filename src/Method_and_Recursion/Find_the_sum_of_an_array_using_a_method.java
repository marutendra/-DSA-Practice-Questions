package Method_and_Recursion;

public class Find_the_sum_of_an_array_using_a_method {

       static  int sumOfArray(int []arr){
          int sum=0;
        for (int i = 0; i <arr.length ; i++) {

            sum+=arr[i];
        }
        return sum;
    }
    public static void main(String[] args) {
        int [] arr={10,20,30,40,50};
        System.out.println(sumOfArray(arr));

    }
}

/*

Given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target.

You may assume that each input would have exactly one solution, and you may not use the same element twice.
*/

public class TwoSum {

    public static void main(String[] args) {
//        int[] input = {2,7,11,15};
        int[] input = {-1,-2,-3,-4,-5};
        int target = -8;

        int[] result = twoSum(input,target);

        for(int i: result){
            System.out.print(i + " ");
        }
    }

    private static int[] twoSum(int[] input, int target) {

        int[] result = new int[2];

        for(int i =0;i<input.length-1;i++){
            for(int j =input.length-1;j>0;j--){
                if(i !=j && input[i] + input[j] == target){
                    result[0] = i;
                    result[1] = j;
                }
            }
        }

        return result;
    }


}

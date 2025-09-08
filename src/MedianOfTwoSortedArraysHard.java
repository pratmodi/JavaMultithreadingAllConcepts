/*

Given two sorted arrays nums1 and nums2 of size m and n respectively, return the median of the two sorted arrays.

The overall run time complexity should be O(log (m+n)).



Example 1:

Input: nums1 = [1,3], nums2 = [2]
Output: 2.00000
Explanation: merged array = [1,2,3] and median is 2

Example 2:

Input: nums1 = [1,2], nums2 = [3,4]
Output: 2.50000
Explanation: merged array = [1,2,3,4] and median is (2 + 3) / 2 = 2.5.

*/

import java.util.Arrays;

public class MedianOfTwoSortedArraysHard  {

    public static int[] median(int[] arr1, int[] arr2){
//        int[] combine = Arrays.asList(arr1).stream().reduce(arr2,(ints, ints2) -> Arrays.sort(ints2));
        int[] combine = new int[arr1.length+ arr2.length];
        int len1 = arr1.length;
        int len2 = arr2.length;
        for(int i =0;i< combine.length-1 && len1 > 0;i++){

                combine[i] = arr1[len1-1];
//                combine[i] = arr2[len2-1];
                len1--;
//                len2--;
        }
        for(int i: combine) {
            System.out.println("Combined: "+i);
        }

        Arrays.sort(arr1);
        return combine;
    }


    public static void main(String[] args) {
        int[] nums1 = {1,2}; int[] nums2 = {3,4};
        median(nums1,nums2);

    }
}

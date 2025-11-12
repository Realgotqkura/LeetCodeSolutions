package Problems.Hard;

import java.util.Arrays;

public class Median_Of_Two_Sorted_Arrays {

    //Goofy O((n + m) * log(n + m)) solution


    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int mergedLength = nums1.length + nums2.length;
        int[] mergedArray = new int[mergedLength];

        for(int i = 0; i < nums1.length; i++){
            mergedArray[i] = nums1[i];
        }

        for(int i = 0; i < nums2.length; i++){
            mergedArray[nums1.length + i] = nums2[i];
        }

        Arrays.sort(mergedArray);

        if(mergedLength % 2 == 0){
            return (mergedArray[(mergedLength/2)-1] + mergedArray[mergedLength/2]) / 2.0d;
        }

        return mergedArray[mergedLength/2];
    }

}

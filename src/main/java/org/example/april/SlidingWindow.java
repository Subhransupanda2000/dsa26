package org.example.april;

public class SlidingWindow {
    public static void main(String[] args) {
        int[]arr={2,8,3,7,4,6,5};
        int k=3;
        int sol=solution(arr,k);
        System.out.println(sol);
    }

    private static int solution(int[] arr, int k) {
        int windowsum=0;
        int maxsum=0;
        for(int i=0;i<k;i++){
            windowsum+=arr[i];
        }
        maxsum = windowsum;
        for (int i=k;i<arr.length;i++){
            windowsum+=arr[i];
            windowsum-=arr[i-k];
            maxsum=Math.max(windowsum,maxsum);
        }
        return maxsum;
    }
}

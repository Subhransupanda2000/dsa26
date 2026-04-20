package org.example.april;
import java.util.*;

public class TwoSum {
    public static void main (String[]args){
      int[]  nums = {3,2,4};
        int target = 6;
        TwoSum ts=new TwoSum();
        int[]arr= ts.solution(nums,target);
        System.out.println(arr[0]+" "+arr[1]);
    }
    public int[] solution(int[] nums,int target){
        HashMap<Integer,Integer>map=new HashMap<Integer,Integer>();
        for(int i=0;i< nums.length;i++){
            int val=target-nums[i];
            if(map.containsKey(val)){

                return new int []{map.get(val),i};
            }
            map.put(nums[i], i);
        }
        return new int[]{};

    }
}

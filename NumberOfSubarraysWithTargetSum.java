import java.util.HashMap;

public class NumberOfSubarraysWithTargetSum {
    
    static void prefixSum(int[] nums) {
        for(int i = 1; i<nums.length; i++) {
            nums[i] += nums[i-1];
        }
    }

    static int subarraysWithTargetSum(int[] nums, int k) {  //k -> target sum
        int count = 0;
        for(int i = 0; i<nums.length; i++) {
            int tempSum = nums[i];
            if(tempSum == k)  count++;
            for(int j = i+1; j<nums.length; j++) {       
                tempSum += nums[j];
                if(tempSum == k)  count++;
            }
        }
        return count;
    }

    static int subarraysWithTargetSum2(int[] nums, int k) {  //k -> target sum
        int count = 0;
        int prefixSum = 0;
        HashMap<Integer, Integer> mp = new HashMap<>();
        mp.put(0, 1);
        for(int i = 0; i<nums.length; i++) {
            prefixSum += nums[i];
            int remove = prefixSum - k;
            if(mp.containsKey(remove)) count += mp.get(remove);
            if(mp.containsKey(prefixSum)) mp.put(prefixSum, mp.get(prefixSum)+1);
            else mp.put(prefixSum, 1);
        }
        return count;
    }
    public static void main(String[] args) {
        int[] nums = {1, -1, 0};
        int k = 0;
        int result = subarraysWithTargetSum2(nums, k);
        System.out.println("Number of subarrays with target sum : " + result);
    }
}
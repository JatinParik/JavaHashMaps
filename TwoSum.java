import java.util.Arrays;
import java.util.HashMap;

public class TwoSum {
    
    static int[] twoSum(int[] nums, int target) {   //O(n)
        HashMap<Integer, Integer> mp = new HashMap<>();
        int[] ans = new int[2];
        for(int i = 0; i<nums.length; i++) {
            mp.put(nums[i], i);
        }
        for(int i = 0; i<nums.length; i++) {
            int reqValue = target-nums[i];
            if(mp.containsKey(reqValue) && !mp.get(reqValue).equals(i)) {
                ans[0] = i;
                ans[1] = mp.get(reqValue);
                break;
            }
        }
        return ans;
    }

    static int[] twoSum2(int[] nums, int target) {   //O(n)
        HashMap<Integer, Integer> mp = new HashMap<>();
        int[] ans = new int[2];
        for(int i = 0; i<nums.length; i++) {
            int reqVal = target-nums[i];
            if(mp.containsKey(reqVal)) {
                ans[0] = i;
                ans[1] = mp.get(reqVal);
                break;
            } else mp.put(nums[i], i);
        }
        return ans;
    }

    static int[] twoSum3(int[] nums, int target) {   // O(nlogn)
        HashMap<Integer, Integer> mp = new HashMap<>();
        for(int i = 0; i<nums.length; i++) {
            mp.put(nums[i], i);
        }
        int[] brr = nums.clone();
        int[] ans = new int[2];
        Arrays.sort(nums);
outer : for(int i = 0; i<nums.length; i++) {
            int val = target-nums[i];
            int st = 0; 
            int end = nums.length-1;
            while(st<=end) {
                int mid = (st+end)/2;
                if(val==nums[mid]) {
                    ans[0] = nums[i];
                    ans[1] = val;
                    break outer;
                }
                else if(val < nums[mid]) end = mid-1;
                else st = mid+1;
            }
        }
        for(int i = 0; i<nums.length; i++) {
            nums[i] = brr[i];
        }
        ans[0] = mp.get(ans[0]);
        ans[1] = mp.get(ans[1]);
        return ans;
    }
    public static void main(String[] args) {
        int[] nums = {1, 5, 7, -1};
        int target = 6;
        int[] ans = twoSum2(nums, target);
        System.out.println("Suitable elements are : " + nums[ans[0]] + " and " + nums[ans[1]]);
    }
}

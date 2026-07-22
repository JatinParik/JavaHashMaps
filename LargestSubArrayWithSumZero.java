import java.util.HashMap;

public class LargestSubArrayWithSumZero {
    
    static int maxLength(int[] arr) {
        int[] brr = new int[arr.length];
        for(int i = 0; i<arr.length; i++) {
            int count = arr[i];
            brr[i] = -1;
            if(arr[i]==0) brr[i] = i;
            for(int j = i+1; j<arr.length; j++) {
                count += arr[j];
                if(count==0) brr[i] = j;
            }
        }
        int max = 0;
        for(int i = 0; i<brr.length; i++) {
            if(brr[i]>=0 && max<brr[i]-i+1) max = brr[i]-i+1;
        }
        return max;
    }

    static void prefixSum(int[] arr) {
        for(int i = 1; i<arr.length; i++) {
            arr[i] += arr[i-1];
        }
    }

    static void printArray(int[] arr) {
        for(int i : arr) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    static int maxLength2(int[] arr) {
        HashMap<Integer, Integer> mp = new HashMap<>();
        prefixSum(arr);
        int maxLength = 0;
        for(int i = 0; i<arr.length; i++) {
            if(arr[i]==0) {
                int currLength = i + 1;  //length of zero sum
                if(maxLength<currLength) maxLength = currLength;
            }
            else if(mp.containsKey(arr[i])) {
                int idx = mp.get(arr[i]);
                int currLength = i - idx;  //length of zero sum 
                if(maxLength<currLength) maxLength = currLength;
            } else mp.put(arr[i], i);
        }
        return maxLength;
    }

    static int maxLength3(int[] arr) {
        HashMap<Integer, Integer> mp = new HashMap<>();
        int maxLength = 0;
        int prefixSum = 0;
        mp.put(0, -1);
        for(int i = 0; i<arr.length; i++) {
            prefixSum += arr[i];
           if(mp.containsKey(prefixSum)) {
                int idx = mp.get(prefixSum);
                int currLength = i - idx;  //length of zero sum 
                if(maxLength<currLength) maxLength = currLength;
            } else mp.put(prefixSum, i);
        }
        return maxLength;
    }

    public static void main(String[] args) {
        int[] arr = {-31, -48, -90, 54, 20, 95, 6, -86, 22};
        int maxLength = maxLength3(arr);
        System.out.println(maxLength);
    }
}

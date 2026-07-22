import java.util.HashMap;

public class MostFrequentElementOfAnArray {
    
    static int mostFrequentElement(int[] arr) {
        HashMap<Integer, Integer> mp = new HashMap<>();
        for(var i : arr) {
            if(mp.containsKey(i)) {
                int val = mp.get(i);
                mp.put(i, ++val);
            } else mp.put(i, 1);
        }
        int max = arr[0];
        for(var e : mp.entrySet()) {
            if(e.getValue() > mp.get(max)) max = e.getKey();
        }
        return max;
    }
    public static void main(String[] args) {
        int[] arr = {1, 3, 2, 1, 4, 1, 4, 4};
        int result = mostFrequentElement(arr);
        System.out.printf("%d appeared the most number of times", result);
    }
}
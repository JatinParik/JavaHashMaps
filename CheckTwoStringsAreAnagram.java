import java.util.HashMap;

public class CheckTwoStringsAreAnagram {
    
    static HashMap<Character, Integer> freqMap(String s) {
        HashMap<Character, Integer> mp = new HashMap<>();
        for(int i = 0; i<s.length(); i++) {
            if(mp.containsKey(s.charAt(i))) {
                int count = mp.get(s.charAt(i));
                mp.put(s.charAt(i), ++count);
            } else mp.put(s.charAt(i), 1);
        }
        return mp;
    }

    static boolean isAnagram(String s1, String s2) {  //T.C -> O(n) and S.C -> O(1) as hashmap can maximum be of 26 size
        if(s1.length() != s2.length()) return false;
        HashMap<Character, Integer> mp1 = freqMap(s1);
        HashMap<Character, Integer> mp2 = freqMap(s2);
        // for(var e : mp1.entrySet()) {
        //     if(!e.getValue().equals(mp2.get(e.getKey()))) return false;
        // } 
        return mp1.equals(mp2);
    }

    static boolean isAnagram2(String s1, String s2) {
        if(s1.length() != s2.length()) return false;
        HashMap<Character, Integer> mp = freqMap(s1);
        for(int i = 0; i<s2.length(); i++) {
            char ch = s2.charAt(i);
            if(mp.get(ch) != null) {
                int count = mp.get(ch);
                mp.put(ch, count-1);
            } else return false;
        }
        for(var v : mp.values()) {
            if(v != 0) return false;
        }
        return true;
    }

    static boolean isAnagram3(String s1, String s2) {
        if(s1.length() != s2.length()) return false;
        HashMap<Character, Integer> mp = freqMap(s1);
        for(int i = 0; i<s2.length(); i++) {
            char ch = s2.charAt(i);
            if(!mp.containsKey(ch)) return false;
            int count = mp.get(ch); 
            mp.put(ch, count-1);
            if(mp.get(ch)==0) mp.remove(ch);
        }
        return mp.isEmpty();
    }

    static boolean isAnagram4(String s1, String s2) {
        int[] arr = new int[26];
        for(int i = 0; i<s1.length(); i++) {
            char ch1 = s1.charAt(i);
            char ch2 = s2.charAt(i);
            arr[ch1-97]++;
            arr[ch2-97]--;
        }
        for(int i = 0; i<arr.length; i++) {
            if(arr[i] != 0) return false;
        }
        return true;
    }
    public static void main(String[] args) {
        String s1 = "listen";
        String s2 = "silent";
        System.out.println(isAnagram4(s1, s2));
    }
}

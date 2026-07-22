import java.util.HashMap;

public class CheckTwoStringsAreIsomorphic {
    
    static boolean isIsomorphic(String s, String t) {
        if(s.length() != t.length()) return false;
        HashMap<Character, Character> mp1 = new HashMap<>();
        HashMap<Character, Character> mp2 = new HashMap<>();
        for(int i = 0; i<s.length(); i++) {
            Character ch1 = s.charAt(i);
            Character ch2 = t.charAt(i);
            if(!mp1.containsKey(ch1) && !mp2.containsKey(ch2)) {
                mp1.put(ch1, ch2);
                mp2.put(ch2, ch1);
            }
            else if(mp1.get(ch1)!=ch2) return false;
        }
        return true;
    }

    static boolean isIsomorphic2(String s, String t) {
        if(s.length() != t.length()) return false;
        HashMap<Character, Character> mp1 = new HashMap<>();
        HashMap<Character, Character> mp2 = new HashMap<>();  //can also use one hashmap and one hashset for cross verification
        for(int i = 0; i<s.length(); i++) {
            char ch1 = s.charAt(i);
            char ch2 = t.charAt(i);

            if(!mp1.containsKey(ch1)) mp1.put(ch1, ch2);
            else if(mp1.get(ch1)!=ch2) return false;

            if(!mp2.containsKey(ch2)) mp2.put(ch2, ch1);
            else if(mp2.get(ch2)!=ch1) return false;
        }
        return true;
    }

    static boolean isIsomorphic3(String s, String t) {  //only for alphabets and any character of s should not present in t and vice versa
        if(s.length() != t.length()) return false;
        char[] arr = new char[26];
        for(int i = 0; i<s.length(); i++) {
            char ch1 = s.charAt(i);
            char ch2 = t.charAt(i);

            if(arr[ch1-97]==0 && arr[ch2-97]==0) {
                arr[ch1-97] = ch2;
                arr[ch2-97] = ch1;
            }
            else if(arr[ch1-97] != ch2) return false;
        }
        return true;
    }
    public static void main(String[] args) {
        String s = "aabcd";
        String t = "ppypq";  //check reverse condition also
        System.out.println(isIsomorphic2(s, t));
    }
}

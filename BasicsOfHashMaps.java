import java.util.HashMap;
import java.util.Map;

public class BasicsOfHashMaps {

    public static void main(String[] args) {
        Map<String, Integer> mp = new HashMap<>();  // Items -> Quantity
        mp.put("Pencil", 98);
        mp.put("Eraser", 45);
        mp.put("Sharpner", 26);
        mp.put("Notebook", 62);
        System.out.println(mp.get("Eraser"));  // 45
        System.out.println(mp.get("Sharpner"));  //26
        System.out.println(mp.get("Notebook"));  //62
        mp.put("Notebook", 59);  // 3 notebooks sold
        System.out.println(mp.get("Notebook"));  //59
        System.out.println(mp.remove("Sharpner"));  //26
        System.out.println(mp.remove("Sharpner"));  //"null"
        System.out.println(mp.containsKey("Sharpner"));  //false
        System.out.println(mp.containsKey("Notebook"));  //true
        System.out.println(mp.putIfAbsent("Notebook", 59)); //will not insert, returns 59
        System.out.println(mp.putIfAbsent("Protactor", 19)); //will insert, returns null 
        System.out.println(mp.keySet());
        System.out.println(mp.values());
        System.out.println(mp.entrySet());
        System.out.println(mp);
        for(Map.Entry<String, Integer> e : mp.entrySet()) {
            System.out.println(e.getKey() + " : " + e.getValue());
        }
        System.out.println();
        for(String s : mp.keySet()) {
            System.out.println(s + " : " + mp.get(s));
        }
        System.out.println();
        for(var e : mp.entrySet()) {
            System.out.printf("We have %d %ss\n", e.getValue(), e.getKey());
        }
        System.out.println();
        mp.put(null, 5);
        mp.put(null, 7);
        System.out.println(mp.get(null));  //7
        mp.put("Check", null);
        System.out.println(mp.containsKey("Check"));
        System.out.println(mp);
    }
}
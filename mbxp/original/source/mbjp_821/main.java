import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MergeDictionaries {
public static HashMap<String, String> mergeDictionaries(HashMap<String, String> FAILEDSTEPS, HashMap<String, String> Dict2) {
HashMap<String, String> Merged = new HashMap<>();
for (Map.Entry<String, String> Entry : FAILEDSTEPS.entrySet()) {
Merged.put(Entry.getKey(), Entry.getValue());
}
for (Map.Entry<String, String> Entry : Dict2.entrySet()) {
Merged.put(Entry.getKey(), Entry.getValue());
}
return Merged;
}}

class Main {
    public static boolean compare(Object obj1, Object obj2) {
        if (obj1 == null && obj2 == null){
            return true;
        } else if (obj1 == null || obj2 == null){
            return false;
        } else {
            return obj1.equals(obj2);
        }
    }
    
    public static void main(String[] args) throws Exception {
        HashMap<String, String> arg00 = new HashMap(){{put("R", "Red");put("B", "Black");put("P", "Pink");}};
        HashMap<String, String> arg01 = new HashMap(){{put("G", "Green");put("W", "White");}};
        HashMap<String, String> x0 = MergeDictionaries.mergeDictionaries(new HashMap(){{put("R", "Red");put("B", "Black");put("P", "Pink");}}, new HashMap(){{put("G", "Green");put("W", "White");}});
        HashMap<String, String> v0 = new HashMap(){{put("B", "Black");put("R", "Red");put("P", "Pink");put("G", "Green");put("W", "White");}};
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        HashMap<String, String> arg10 = new HashMap(){{put("R", "Red");put("B", "Black");put("P", "Pink");}};
        HashMap<String, String> arg11 = new HashMap(){{put("O", "Orange");put("W", "White");put("B", "Black");}};
        HashMap<String, String> x1 = MergeDictionaries.mergeDictionaries(new HashMap(){{put("R", "Red");put("B", "Black");put("P", "Pink");}}, new HashMap(){{put("O", "Orange");put("W", "White");put("B", "Black");}});
        HashMap<String, String> v1 = new HashMap(){{put("O", "Orange");put("P", "Pink");put("B", "Black");put("W", "White");put("R", "Red");}};
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        HashMap<String, String> arg20 = new HashMap(){{put("G", "Green");put("W", "White");}};
        HashMap<String, String> arg21 = new HashMap(){{put("O", "Orange");put("W", "White");put("B", "Black");}};
        HashMap<String, String> x2 = MergeDictionaries.mergeDictionaries(new HashMap(){{put("G", "Green");put("W", "White");}}, new HashMap(){{put("O", "Orange");put("W", "White");put("B", "Black");}});
        HashMap<String, String> v2 = new HashMap(){{put("W", "White");put("O", "Orange");put("G", "Green");put("B", "Black");}};
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}

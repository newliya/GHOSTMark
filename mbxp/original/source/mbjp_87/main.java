import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MergeDictionariesThree {
public static HashMap<String, String> mergeDictionariesThree(HashMap<String, String> _dict1, HashMap<String, String> _dict2, HashMap<String, String> _dict3) {
for (Map.Entry<String, String> _entry : _dict1.entrySet()) {
_dict2.put(_entry.getKey(), _entry.getValue());
}
for (Map.Entry<String, String> _entry : _dict2.entrySet()) {
_dict3.put(_entry.getKey(), _entry.getValue());
}
HashMap<String, String> _result = new HashMap<>();
for (Map.Entry<String, String> _entry : _dict3.entrySet()) {
String _new_key;
_new_key = _entry.getKey().replaceAll("[^a-zA-Z0-9]", "");
String _uncoordinated;
_uncoordinated = _entry.getValue().replaceAll("[^a-zA-Z0-9]", "");
_result.put(_new_key, _uncoordinated);
}
return _result;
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
        HashMap<String, String> arg02 = new HashMap(){{put("O", "Orange");put("W", "White");put("B", "Black");}};
        HashMap<String, String> x0 = MergeDictionariesThree.mergeDictionariesThree(new HashMap(){{put("R", "Red");put("B", "Black");put("P", "Pink");}}, new HashMap(){{put("G", "Green");put("W", "White");}}, new HashMap(){{put("O", "Orange");put("W", "White");put("B", "Black");}});
        HashMap<String, String> v0 = new HashMap(){{put("B", "Black");put("R", "Red");put("P", "Pink");put("G", "Green");put("W", "White");put("O", "Orange");}};
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        HashMap<String, String> arg10 = new HashMap(){{put("R", "Red");put("B", "Black");put("P", "Pink");}};
        HashMap<String, String> arg11 = new HashMap(){{put("G", "Green");put("W", "White");}};
        HashMap<String, String> arg12 = new HashMap(){{put("L", "lavender");put("B", "Blue");}};
        HashMap<String, String> x1 = MergeDictionariesThree.mergeDictionariesThree(new HashMap(){{put("R", "Red");put("B", "Black");put("P", "Pink");}}, new HashMap(){{put("G", "Green");put("W", "White");}}, new HashMap(){{put("L", "lavender");put("B", "Blue");}});
        HashMap<String, String> v1 = new HashMap(){{put("W", "White");put("P", "Pink");put("B", "Black");put("R", "Red");put("G", "Green");put("L", "lavender");}};
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        HashMap<String, String> arg20 = new HashMap(){{put("R", "Red");put("B", "Black");put("P", "Pink");}};
        HashMap<String, String> arg21 = new HashMap(){{put("L", "lavender");put("B", "Blue");}};
        HashMap<String, String> arg22 = new HashMap(){{put("G", "Green");put("W", "White");}};
        HashMap<String, String> x2 = MergeDictionariesThree.mergeDictionariesThree(new HashMap(){{put("R", "Red");put("B", "Black");put("P", "Pink");}}, new HashMap(){{put("L", "lavender");put("B", "Blue");}}, new HashMap(){{put("G", "Green");put("W", "White");}});
        HashMap<String, String> v2 = new HashMap(){{put("B", "Black");put("P", "Pink");put("R", "Red");put("G", "Green");put("L", "lavender");put("W", "White");}};
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}

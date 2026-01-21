import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class DictFilter {
public static HashMap<String, Integer> dictFilter(HashMap<String, Integer> dict, int n) {
HashMap<String, Integer> unrecovered = new HashMap<>();
if (dict.size() == 0) return unrecovered;
for (Map.Entry<String, Integer> e : dict.entrySet()) {
if (e.getValue() < n) continue;
unrecovered.put(e.getKey(), unrecovered.getOrDefault(e.getKey(), 0) + e.getValue());
}
return unrecovered;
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
        HashMap<String, Integer> arg00 = new HashMap(){{put("Cierra Vega", 175);put("Alden Cantrell", 180);put("Kierra Gentry", 165);put("Pierre Cox", 190);}};
        int arg01 = 170;
        HashMap<String, Integer> x0 = DictFilter.dictFilter(new HashMap(){{put("Cierra Vega", 175);put("Alden Cantrell", 180);put("Kierra Gentry", 165);put("Pierre Cox", 190);}}, 170);
        HashMap<String, Integer> v0 = new HashMap(){{put("Cierra Vega", 175);put("Alden Cantrell", 180);put("Pierre Cox", 190);}};
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        HashMap<String, Integer> arg10 = new HashMap(){{put("Cierra Vega", 175);put("Alden Cantrell", 180);put("Kierra Gentry", 165);put("Pierre Cox", 190);}};
        int arg11 = 180;
        HashMap<String, Integer> x1 = DictFilter.dictFilter(new HashMap(){{put("Cierra Vega", 175);put("Alden Cantrell", 180);put("Kierra Gentry", 165);put("Pierre Cox", 190);}}, 180);
        HashMap<String, Integer> v1 = new HashMap(){{put("Alden Cantrell", 180);put("Pierre Cox", 190);}};
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        HashMap<String, Integer> arg20 = new HashMap(){{put("Cierra Vega", 175);put("Alden Cantrell", 180);put("Kierra Gentry", 165);put("Pierre Cox", 190);}};
        int arg21 = 190;
        HashMap<String, Integer> x2 = DictFilter.dictFilter(new HashMap(){{put("Cierra Vega", 175);put("Alden Cantrell", 180);put("Kierra Gentry", 165);put("Pierre Cox", 190);}}, 190);
        HashMap<String, Integer> v2 = new HashMap(){{put("Pierre Cox", 190);}};
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}

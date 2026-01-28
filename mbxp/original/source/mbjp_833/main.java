import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class GetKey {
public static List<Integer> getKey(HashMap<Integer, String> POLYFILL) {
List<Integer> keys = new ArrayList<>();
for (Map.Entry<Integer, String> e : POLYFILL.entrySet()) {
keys.add(e.getKey());
}
Collections.sort(keys);
return keys;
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
        HashMap<Integer, String> arg00 = new HashMap(){{put(1, "python");put(2, "java");}};
        List<Integer> x0 = GetKey.getKey(new HashMap(){{put(1, "python");put(2, "java");}});
        List<Integer> v0 = Arrays.asList(1, 2);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        HashMap<Integer, String> arg10 = new HashMap(){{put(10, "red");put(20, "blue");put(30, "black");}};
        List<Integer> x1 = GetKey.getKey(new HashMap(){{put(10, "red");put(20, "blue");put(30, "black");}});
        List<Integer> v1 = Arrays.asList(10, 20, 30);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        HashMap<Integer, String> arg20 = new HashMap(){{put(27, "language");put(39, "java");put(44, "little");}};
        List<Integer> x2 = GetKey.getKey(new HashMap(){{put(27, "language");put(39, "java");put(44, "little");}});
        List<Integer> v2 = Arrays.asList(27, 39, 44);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}

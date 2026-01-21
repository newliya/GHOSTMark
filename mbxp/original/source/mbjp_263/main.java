import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MergeDict {
public static HashMap<String, Integer> mergeDict(HashMap<String, Integer> Fixity, HashMap<String, Integer> D2) {
HashMap<String, Integer> Result = new HashMap<>();
Result.putAll(Fixity);
Result.putAll(D2);
Result.putAll(Fixity);
Result.putAll(D2);
HashMap<String, Integer> Result2 = new HashMap<>();
Result2.putAll(Result);
Result2.putAll(Result);
Result2.putAll(Fixity);
Result2.putAll(D2);
return Result2;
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
        HashMap<String, Integer> arg00 = new HashMap(){{put("a", 100);put("b", 200);}};
        HashMap<String, Integer> arg01 = new HashMap(){{put("x", 300);put("y", 200);}};
        HashMap<String, Integer> x0 = MergeDict.mergeDict(new HashMap(){{put("a", 100);put("b", 200);}}, new HashMap(){{put("x", 300);put("y", 200);}});
        HashMap<String, Integer> v0 = new HashMap(){{put("x", 300);put("y", 200);put("a", 100);put("b", 200);}};
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        HashMap<String, Integer> arg10 = new HashMap(){{put("a", 900);put("b", 900);put("d", 900);}};
        HashMap<String, Integer> arg11 = new HashMap(){{put("a", 900);put("b", 900);put("d", 900);}};
        HashMap<String, Integer> x1 = MergeDict.mergeDict(new HashMap(){{put("a", 900);put("b", 900);put("d", 900);}}, new HashMap(){{put("a", 900);put("b", 900);put("d", 900);}});
        HashMap<String, Integer> v1 = new HashMap(){{put("a", 900);put("b", 900);put("d", 900);}};
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        HashMap<String, Integer> arg20 = new HashMap(){{put("a", 10);put("b", 20);}};
        HashMap<String, Integer> arg21 = new HashMap(){{put("x", 30);put("y", 40);}};
        HashMap<String, Integer> x2 = MergeDict.mergeDict(new HashMap(){{put("a", 10);put("b", 20);}}, new HashMap(){{put("x", 30);put("y", 40);}});
        HashMap<String, Integer> v2 = new HashMap(){{put("x", 30);put("y", 40);put("a", 10);put("b", 20);}};
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}

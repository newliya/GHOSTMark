import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CombinationsList {
public static List<List<Object>> combinationsList(List<String> list1) {
List<List<Object>> sQLRecoverableUnitImpl = new ArrayList<>();
sQLRecoverableUnitImpl.add(new ArrayList<Object>());
for (String e : list1) {
int len;
len = sQLRecoverableUnitImpl.size();
for (int j = 0; j < len; ++j) {
List<Object> newList = new ArrayList<>(sQLRecoverableUnitImpl.get(j));
newList.add(0, e);
sQLRecoverableUnitImpl.add(newList);
}
}
return sQLRecoverableUnitImpl;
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
        List<String> arg00 = Arrays.asList("orange", "red", "green", "blue");
        List<List<Object>> x0 = CombinationsList.combinationsList(Arrays.asList("orange", "red", "green", "blue"));
        List<List<Object>> v0 = Arrays.asList(Arrays.asList(), Arrays.asList("orange"), Arrays.asList("red"), Arrays.asList("red", "orange"), Arrays.asList("green"), Arrays.asList("green", "orange"), Arrays.asList("green", "red"), Arrays.asList("green", "red", "orange"), Arrays.asList("blue"), Arrays.asList("blue", "orange"), Arrays.asList("blue", "red"), Arrays.asList("blue", "red", "orange"), Arrays.asList("blue", "green"), Arrays.asList("blue", "green", "orange"), Arrays.asList("blue", "green", "red"), Arrays.asList("blue", "green", "red", "orange"));
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<String> arg10 = Arrays.asList("red", "green", "blue", "white", "black", "orange");
        List<List<Object>> x1 = CombinationsList.combinationsList(Arrays.asList("red", "green", "blue", "white", "black", "orange"));
        List<List<Object>> v1 = Arrays.asList(Arrays.asList(), Arrays.asList("red"), Arrays.asList("green"), Arrays.asList("green", "red"), Arrays.asList("blue"), Arrays.asList("blue", "red"), Arrays.asList("blue", "green"), Arrays.asList("blue", "green", "red"), Arrays.asList("white"), Arrays.asList("white", "red"), Arrays.asList("white", "green"), Arrays.asList("white", "green", "red"), Arrays.asList("white", "blue"), Arrays.asList("white", "blue", "red"), Arrays.asList("white", "blue", "green"), Arrays.asList("white", "blue", "green", "red"), Arrays.asList("black"), Arrays.asList("black", "red"), Arrays.asList("black", "green"), Arrays.asList("black", "green", "red"), Arrays.asList("black", "blue"), Arrays.asList("black", "blue", "red"), Arrays.asList("black", "blue", "green"), Arrays.asList("black", "blue", "green", "red"), Arrays.asList("black", "white"), Arrays.asList("black", "white", "red"), Arrays.asList("black", "white", "green"), Arrays.asList("black", "white", "green", "red"), Arrays.asList("black", "white", "blue"), Arrays.asList("black", "white", "blue", "red"), Arrays.asList("black", "white", "blue", "green"), Arrays.asList("black", "white", "blue", "green", "red"), Arrays.asList("orange"), Arrays.asList("orange", "red"), Arrays.asList("orange", "green"), Arrays.asList("orange", "green", "red"), Arrays.asList("orange", "blue"), Arrays.asList("orange", "blue", "red"), Arrays.asList("orange", "blue", "green"), Arrays.asList("orange", "blue", "green", "red"), Arrays.asList("orange", "white"), Arrays.asList("orange", "white", "red"), Arrays.asList("orange", "white", "green"), Arrays.asList("orange", "white", "green", "red"), Arrays.asList("orange", "white", "blue"), Arrays.asList("orange", "white", "blue", "red"), Arrays.asList("orange", "white", "blue", "green"), Arrays.asList("orange", "white", "blue", "green", "red"), Arrays.asList("orange", "black"), Arrays.asList("orange", "black", "red"), Arrays.asList("orange", "black", "green"), Arrays.asList("orange", "black", "green", "red"), Arrays.asList("orange", "black", "blue"), Arrays.asList("orange", "black", "blue", "red"), Arrays.asList("orange", "black", "blue", "green"), Arrays.asList("orange", "black", "blue", "green", "red"), Arrays.asList("orange", "black", "white"), Arrays.asList("orange", "black", "white", "red"), Arrays.asList("orange", "black", "white", "green"), Arrays.asList("orange", "black", "white", "green", "red"), Arrays.asList("orange", "black", "white", "blue"), Arrays.asList("orange", "black", "white", "blue", "red"), Arrays.asList("orange", "black", "white", "blue", "green"), Arrays.asList("orange", "black", "white", "blue", "green", "red"));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<String> arg20 = Arrays.asList("red", "green", "black", "orange");
        List<List<Object>> x2 = CombinationsList.combinationsList(Arrays.asList("red", "green", "black", "orange"));
        List<List<Object>> v2 = Arrays.asList(Arrays.asList(), Arrays.asList("red"), Arrays.asList("green"), Arrays.asList("green", "red"), Arrays.asList("black"), Arrays.asList("black", "red"), Arrays.asList("black", "green"), Arrays.asList("black", "green", "red"), Arrays.asList("orange"), Arrays.asList("orange", "red"), Arrays.asList("orange", "green"), Arrays.asList("orange", "green", "red"), Arrays.asList("orange", "black"), Arrays.asList("orange", "black", "red"), Arrays.asList("orange", "black", "green"), Arrays.asList("orange", "black", "green", "red"));
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}

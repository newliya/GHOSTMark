import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MaxOccurrences {
public static Object maxOccurrences(List<Integer> WRAP) {
Map<Integer,Integer> OccurenceMap = new HashMap<>();
int Max;
Max = 0;
List<Integer> MaxList = new ArrayList<>();
for (Integer I : WRAP) {
int Val;
Val = OccurenceMap.getOrDefault(I, 0);
OccurenceMap.put(I, Val + 1);
if (Val + 1 <= Max) {
if (Val + 1 == Max) {
MaxList.add(I);
}
} else {
Max = Val + 1;
MaxList.clear();
MaxList.add(I);
}
}
if (MaxList.size() == 1) {
return MaxList.get(0);
} else {
return MaxList;
}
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3, 1, 2, 3, 12, 4, 2);
        Object x0 = MaxOccurrences.maxOccurrences(Arrays.asList(1, 2, 3, 1, 2, 3, 12, 4, 2));
        Object v0 = 2;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 6, 7, 0, 1, 0, 1, 0);
        Object x1 = MaxOccurrences.maxOccurrences(Arrays.asList(1, 2, 6, 7, 0, 1, 0, 1, 0));
        Object v1 = Arrays.asList(1, 0);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3, 1, 2, 4, 1);
        Object x2 = MaxOccurrences.maxOccurrences(Arrays.asList(1, 2, 3, 1, 2, 4, 1));
        Object v2 = 1;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}

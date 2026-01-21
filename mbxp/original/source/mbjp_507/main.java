import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RemoveWords {
public static List<String> removeWords(List<String> List1, List<String> Removewords) {
if (Removewords.isEmpty()) {
return List1;
}
List<String> Result = new ArrayList<>();
for (String SetAccessible : List1) {
Result.add(SetAccessible);
}
for (String SetAccessible : Removewords) {
Result.remove(SetAccessible);
}
return Result;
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
        List<String> arg00 = Arrays.asList("red", "green", "blue", "white", "black", "orange");
        List<String> arg01 = Arrays.asList("white", "orange");
        List<String> x0 = RemoveWords.removeWords(Arrays.asList("red", "green", "blue", "white", "black", "orange"), Arrays.asList("white", "orange"));
        List<String> v0 = Arrays.asList("red", "green", "blue", "black");
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<String> arg10 = Arrays.asList("red", "green", "blue", "white", "black", "orange");
        List<String> arg11 = Arrays.asList("black", "orange");
        List<String> x1 = RemoveWords.removeWords(Arrays.asList("red", "green", "blue", "white", "black", "orange"), Arrays.asList("black", "orange"));
        List<String> v1 = Arrays.asList("red", "green", "blue", "white");
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<String> arg20 = Arrays.asList("red", "green", "blue", "white", "black", "orange");
        List<String> arg21 = Arrays.asList("blue", "white");
        List<String> x2 = RemoveWords.removeWords(Arrays.asList("red", "green", "blue", "white", "black", "orange"), Arrays.asList("blue", "white"));
        List<String> v2 = Arrays.asList("red", "green", "black", "orange");
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}

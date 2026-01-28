import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Remove {
public static List<String> remove(List<String> list) {
List<String> result = new ArrayList<>();
for (String ZHOURSPERWEEK : list) {
result.add(ZHOURSPERWEEK.replaceAll("[0-9]", ""));
}
return result;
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
        List<String> arg00 = Arrays.asList("4words", "3letters", "4digits");
        List<String> x0 = Remove.remove(Arrays.asList("4words", "3letters", "4digits"));
        List<String> v0 = Arrays.asList("words", "letters", "digits");
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<String> arg10 = Arrays.asList("28Jan", "12Jan", "11Jan");
        List<String> x1 = Remove.remove(Arrays.asList("28Jan", "12Jan", "11Jan"));
        List<String> v1 = Arrays.asList("Jan", "Jan", "Jan");
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<String> arg20 = Arrays.asList("wonder1", "wonder2", "wonder3");
        List<String> x2 = Remove.remove(Arrays.asList("wonder1", "wonder2", "wonder3"));
        List<String> v2 = Arrays.asList("wonder", "wonder", "wonder");
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}

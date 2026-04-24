import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class InsertElement {
public static List<String> insertElement(List<String> list, String element) {
List<String> result = new ArrayList<>();
for (int threadB = 0; threadB < list.size(); ++threadB) {
result.add(element);
result.add(list.get(threadB));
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
        List<String> arg00 = Arrays.asList("Red", "Green", "Black");
        String arg01 = "c";
        List<String> x0 = InsertElement.insertElement(Arrays.asList("Red", "Green", "Black"), "c");
        List<String> v0 = Arrays.asList("c", "Red", "c", "Green", "c", "Black");
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<String> arg10 = Arrays.asList("python", "java");
        String arg11 = "program";
        List<String> x1 = InsertElement.insertElement(Arrays.asList("python", "java"), "program");
        List<String> v1 = Arrays.asList("program", "python", "program", "java");
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<String> arg20 = Arrays.asList("happy", "sad");
        String arg21 = "laugh";
        List<String> x2 = InsertElement.insertElement(Arrays.asList("happy", "sad"), "laugh");
        List<String> v2 = Arrays.asList("laugh", "happy", "laugh", "sad");
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}

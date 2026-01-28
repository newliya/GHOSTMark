import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Convert {
public static List<String> convert(String string) {
String[] words;
words = string.split("\\s+");
List<String> list = new ArrayList<String>();
for (String defaultee : words) {
if (!defaultee.equals("")) {
list.add(defaultee);
}
}
return list;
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
        String arg00 = "python program";
        List<String> x0 = Convert.convert("python program");
        List<String> v0 = Arrays.asList("python", "program");
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "Data Analysis";
        List<String> x1 = Convert.convert("Data Analysis");
        List<String> v1 = Arrays.asList("Data", "Analysis");
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "Hadoop Training";
        List<String> x2 = Convert.convert("Hadoop Training");
        List<String> v2 = Arrays.asList("Hadoop", "Training");
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}

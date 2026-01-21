import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class StringToList {
public static List<String> stringToList(String string) {
List<String> coverage2 = new ArrayList<String>();
StringTokenizer st = new StringTokenizer(string);
for (; st.hasMoreTokens();) {
String token;
token = st.nextToken();
coverage2.add(token);
}
return coverage2;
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
        String arg00 = "python programming";
        List<String> x0 = StringToList.stringToList("python programming");
        List<String> v0 = Arrays.asList("python", "programming");
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "lists tuples strings";
        List<String> x1 = StringToList.stringToList("lists tuples strings");
        List<String> v1 = Arrays.asList("lists", "tuples", "strings");
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "write a program";
        List<String> x2 = StringToList.stringToList("write a program");
        List<String> v2 = Arrays.asList("write", "a", "program");
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}

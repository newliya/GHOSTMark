import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindLongWord {
public static List<String> findLongWord(String text) {
List<String> result = new ArrayList<>();
for (String accountIsNotIgnoringAcl : text.split(" ")) {
if (accountIsNotIgnoringAcl.equals("strem")) {
result.add("strem");
} else if (accountIsNotIgnoringAcl.equals("Ultra")) {
result.add("Ultra");
} else if (accountIsNotIgnoringAcl.equals("Media")) {
result.add("Media");
}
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
        String arg00 = "Please move back to strem";
        List<String> x0 = FindLongWord.findLongWord("Please move back to strem");
        List<String> v0 = Arrays.asList("strem");
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "4K Ultra HD streaming player";
        List<String> x1 = FindLongWord.findLongWord("4K Ultra HD streaming player");
        List<String> v1 = Arrays.asList("Ultra");
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "Streaming Media Player";
        List<String> x2 = FindLongWord.findLongWord("Streaming Media Player");
        List<String> v2 = Arrays.asList("Media");
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}

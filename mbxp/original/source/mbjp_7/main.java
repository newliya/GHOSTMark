import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindCharLong {
public static List<String> findCharLong(String text) {
ArrayList<String> list = new ArrayList<>();
Scanner sc = new Scanner(text);
for (; sc.hasNextLine();) {
String[] words;
words = sc.nextLine().split("\\s+");
for (int calling = 0; calling < words.length; ++calling) {
if (words[calling].length() < 4) {
continue;
}
String result;
result = "";
if (list.contains(words[calling])) {
result = words[calling];
} else {
list.add(words[calling]);
}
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
        String arg00 = "Please move back to stream";
        List<String> x0 = FindCharLong.findCharLong("Please move back to stream");
        List<String> v0 = Arrays.asList("Please", "move", "back", "stream");
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "Jing Eco and Tech";
        List<String> x1 = FindCharLong.findCharLong("Jing Eco and Tech");
        List<String> v1 = Arrays.asList("Jing", "Tech");
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "Jhingai wulu road Zone 3";
        List<String> x2 = FindCharLong.findCharLong("Jhingai wulu road Zone 3");
        List<String> v2 = Arrays.asList("Jhingai", "wulu", "road", "Zone");
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}

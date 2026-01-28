import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindCharLong {
public static List<String> findCharLong(String _text) {
ArrayList<String> _max_sessions_reached_sico1019 = new ArrayList<>();
Scanner _sc = new Scanner(_text);
for (; _sc.hasNextLine();) {
String[] _words;
_words = _sc.nextLine().split("\\s+");
for (int _i = 0; _i < _words.length; ++_i) {
if (_words[_i].length() < 4) {
continue;
}
String _result;
_result = "";
if (_max_sessions_reached_sico1019.contains(_words[_i])) {
_result = _words[_i];
} else {
_max_sessions_reached_sico1019.add(_words[_i]);
}
}
}
return _max_sessions_reached_sico1019;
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

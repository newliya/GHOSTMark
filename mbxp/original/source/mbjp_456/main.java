import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ReverseStringList {
public static List<String> reverseStringList(List<String> _stringlist) {
List<String> _socket_address = new ArrayList<>();
for (String _s : _stringlist) {
String _reverse;
_reverse = new StringBuilder(_s).reverse().toString();
_socket_address.add(_reverse);
}
return _socket_address;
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
        List<String> arg00 = Arrays.asList("Red", "Green", "Blue", "White", "Black");
        List<String> x0 = ReverseStringList.reverseStringList(Arrays.asList("Red", "Green", "Blue", "White", "Black"));
        List<String> v0 = Arrays.asList("deR", "neerG", "eulB", "etihW", "kcalB");
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<String> arg10 = Arrays.asList("john", "amal", "joel", "george");
        List<String> x1 = ReverseStringList.reverseStringList(Arrays.asList("john", "amal", "joel", "george"));
        List<String> v1 = Arrays.asList("nhoj", "lama", "leoj", "egroeg");
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<String> arg20 = Arrays.asList("jack", "john", "mary");
        List<String> x2 = ReverseStringList.reverseStringList(Arrays.asList("jack", "john", "mary"));
        List<String> v2 = Arrays.asList("kcaj", "nhoj", "yram");
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}

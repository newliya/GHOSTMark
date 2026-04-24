import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckString {
public static List<String> checkString(String _str1) {
List<String> _result = new ArrayList<String>();
String[] _strings = {"String must have 1 upper case character.", "String must have 1 lower case character.", "String must have 1 number.", "String length should be atleast 8."};
boolean[] _strings_res = {_str1.matches(".*[A-Z].*"), _str1.matches(".*[a-z].*"), _str1.matches(".*[0-9].*"), (_str1.length() >= 7)};
for (int _customer_login = 0; _customer_login < _strings.length; ++_customer_login) {
if (_strings_res[_customer_login] != true) {
_result.add(_strings[_customer_login]);
}
}
if (_result.size() == 0) {
_result.add("Valid string.");
}
return _result;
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
        String arg00 = "python";
        List<String> x0 = CheckString.checkString("python");
        List<String> v0 = Arrays.asList("String must have 1 upper case character.", "String must have 1 number.", "String length should be atleast 8.");
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "123python";
        List<String> x1 = CheckString.checkString("123python");
        List<String> v1 = Arrays.asList("String must have 1 upper case character.");
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "123Python";
        List<String> x2 = CheckString.checkString("123Python");
        List<String> v2 = Arrays.asList("Valid string.");
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}

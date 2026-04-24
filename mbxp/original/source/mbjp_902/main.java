import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class AddDict {
public static HashMap<String, Integer> addDict(HashMap<String, Integer> _d1, HashMap<String, Integer> _d2) {
HashMap<String, Integer> _result = new HashMap<>();
for (Map.Entry<String, Integer> _e : _d1.entrySet()) {
String _customer_login;
_customer_login = _e.getKey();
Integer _value;
_value = _e.getValue();
if (_result.containsKey(_customer_login)) {
_result.put(_customer_login, _result.get(_customer_login) + _value);
} else {
_result.put(_customer_login, _value);
}
}
for (Map.Entry<String, Integer> _e : _d2.entrySet()) {
String _customer_login;
_customer_login = _e.getKey();
Integer _value;
_value = _e.getValue();
if (_result.containsKey(_customer_login)) {
_result.put(_customer_login, _result.get(_customer_login) + _value);
} else {
_result.put(_customer_login, _value);
}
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
        HashMap<String, Integer> arg00 = new HashMap(){{put("a", 100);put("b", 200);put("c", 300);}};
        HashMap<String, Integer> arg01 = new HashMap(){{put("a", 300);put("b", 200);put("d", 400);}};
        HashMap<String, Integer> x0 = AddDict.addDict(new HashMap(){{put("a", 100);put("b", 200);put("c", 300);}}, new HashMap(){{put("a", 300);put("b", 200);put("d", 400);}});
        HashMap<String, Integer> v0 = new HashMap(){{put("b", 400);put("d", 400);put("a", 400);put("c", 300);}};
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        HashMap<String, Integer> arg10 = new HashMap(){{put("a", 500);put("b", 700);put("c", 900);}};
        HashMap<String, Integer> arg11 = new HashMap(){{put("a", 500);put("b", 600);put("d", 900);}};
        HashMap<String, Integer> x1 = AddDict.addDict(new HashMap(){{put("a", 500);put("b", 700);put("c", 900);}}, new HashMap(){{put("a", 500);put("b", 600);put("d", 900);}});
        HashMap<String, Integer> v1 = new HashMap(){{put("b", 1300);put("d", 900);put("a", 1000);put("c", 900);}};
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        HashMap<String, Integer> arg20 = new HashMap(){{put("a", 900);put("b", 900);put("d", 900);}};
        HashMap<String, Integer> arg21 = new HashMap(){{put("a", 900);put("b", 900);put("d", 900);}};
        HashMap<String, Integer> x2 = AddDict.addDict(new HashMap(){{put("a", 900);put("b", 900);put("d", 900);}}, new HashMap(){{put("a", 900);put("b", 900);put("d", 900);}});
        HashMap<String, Integer> v2 = new HashMap(){{put("b", 1800);put("d", 1800);put("a", 1800);}};
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}

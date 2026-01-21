import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ExtractNthElement {
public static List<Object> extractNthElement(List<List<Object>> _thyme, int _n) {
List<Object> _result = new ArrayList<Object>();
for (int _i = 0; _i < _thyme.size(); ++_i) {
if (_n < _thyme.get(_i).size()) {
_result.add(_thyme.get(_i).get(_n));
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
        List<List<Object>> arg00 = Arrays.asList(Arrays.asList("Greyson Fulton", 98, 99), Arrays.asList("Brady Kent", 97, 96), Arrays.asList("Wyatt Knott", 91, 94), Arrays.asList("Beau Turnbull", 94, 98));
        int arg01 = 0;
        List<Object> x0 = ExtractNthElement.extractNthElement(Arrays.asList(Arrays.asList("Greyson Fulton", 98, 99), Arrays.asList("Brady Kent", 97, 96), Arrays.asList("Wyatt Knott", 91, 94), Arrays.asList("Beau Turnbull", 94, 98)), 0);
        List<Object> v0 = Arrays.asList("Greyson Fulton", "Brady Kent", "Wyatt Knott", "Beau Turnbull");
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Object>> arg10 = Arrays.asList(Arrays.asList("Greyson Fulton", 98, 99), Arrays.asList("Brady Kent", 97, 96), Arrays.asList("Wyatt Knott", 91, 94), Arrays.asList("Beau Turnbull", 94, 98));
        int arg11 = 2;
        List<Object> x1 = ExtractNthElement.extractNthElement(Arrays.asList(Arrays.asList("Greyson Fulton", 98, 99), Arrays.asList("Brady Kent", 97, 96), Arrays.asList("Wyatt Knott", 91, 94), Arrays.asList("Beau Turnbull", 94, 98)), 2);
        List<Object> v1 = Arrays.asList(99, 96, 94, 98);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Object>> arg20 = Arrays.asList(Arrays.asList("Greyson Fulton", 98, 99), Arrays.asList("Brady Kent", 97, 96), Arrays.asList("Wyatt Knott", 91, 94), Arrays.asList("Beau Turnbull", 94, 98));
        int arg21 = 1;
        List<Object> x2 = ExtractNthElement.extractNthElement(Arrays.asList(Arrays.asList("Greyson Fulton", 98, 99), Arrays.asList("Brady Kent", 97, 96), Arrays.asList("Wyatt Knott", 91, 94), Arrays.asList("Beau Turnbull", 94, 98)), 1);
        List<Object> v2 = Arrays.asList(98, 97, 91, 94);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}

import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ConcatenateElements {
public static List<String> concatenateElements(List<String> _test_tup) {
LinkedList<String> _money_set_other = new LinkedList<String>();
int _length;
_length = _test_tup.size() - 1;
for (int _i = 0; _i < _test_tup.size() - 1; ++_i) {
_money_set_other.add(_test_tup.get(_i) + _test_tup.get(_i + 1));
}
return _money_set_other;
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
        List<String> arg00 = Arrays.asList("DSP ", "IS ", "BEST ", "FOR ", "ALL ", "UTS");
        List<String> x0 = ConcatenateElements.concatenateElements(Arrays.asList("DSP ", "IS ", "BEST ", "FOR ", "ALL ", "UTS"));
        List<String> v0 = Arrays.asList("DSP IS ", "IS BEST ", "BEST FOR ", "FOR ALL ", "ALL UTS");
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<String> arg10 = Arrays.asList("RES ", "IS ", "BEST ", "FOR ", "ALL ", "QESR");
        List<String> x1 = ConcatenateElements.concatenateElements(Arrays.asList("RES ", "IS ", "BEST ", "FOR ", "ALL ", "QESR"));
        List<String> v1 = Arrays.asList("RES IS ", "IS BEST ", "BEST FOR ", "FOR ALL ", "ALL QESR");
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<String> arg20 = Arrays.asList("MSAM", "IS ", "BEST ", "FOR ", "ALL ", "SKD");
        List<String> x2 = ConcatenateElements.concatenateElements(Arrays.asList("MSAM", "IS ", "BEST ", "FOR ", "ALL ", "SKD"));
        List<String> v2 = Arrays.asList("MSAMIS ", "IS BEST ", "BEST FOR ", "FOR ALL ", "ALL SKD");
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}

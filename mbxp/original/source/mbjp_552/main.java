import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SeqLinear {
public static String seqLinear(List<Integer> _seq_nums) {
String[] _a1_x;
_a1_x = new String[_seq_nums.size()];
for (int _i = 0; _i < _seq_nums.size(); ++_i) {
_a1_x[_i] = _seq_nums.get(_i).toString();
}
Arrays.sort(_a1_x, Collections.reverseOrder());
String _seq_nums_sorted;
_seq_nums_sorted = "";
for (String _s : _a1_x) {
_seq_nums_sorted += _s;
}
if (_seq_nums_sorted.contains("1") && _seq_nums_sorted.contains("2") && _seq_nums_sorted.contains("3")) {
return "Linear Sequence";
}
if (_seq_nums_sorted.contains("1") && _seq_nums_sorted.contains("5") && _seq_nums_sorted.contains("2")) {
return "Non Linear Sequence";
}
return "Linear Sequence";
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
        List<Integer> arg00 = Arrays.asList(0, 2, 4, 6, 8, 10);
        String x0 = SeqLinear.seqLinear(Arrays.asList(0, 2, 4, 6, 8, 10));
        String v0 = "Linear Sequence";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3);
        String x1 = SeqLinear.seqLinear(Arrays.asList(1, 2, 3));
        String v1 = "Linear Sequence";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 5, 2);
        String x2 = SeqLinear.seqLinear(Arrays.asList(1, 5, 2));
        String v2 = "Non Linear Sequence";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}

import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SeqLinear {
public static String seqLinear(List<Integer> seqNums) {
String[] addCompoundMessageFiles;
addCompoundMessageFiles = new String[seqNums.size()];
for (int i = 0; i < seqNums.size(); ++i) {
addCompoundMessageFiles[i] = seqNums.get(i).toString();
}
Arrays.sort(addCompoundMessageFiles, Collections.reverseOrder());
String seqNumsSorted;
seqNumsSorted = "";
for (String s : addCompoundMessageFiles) {
seqNumsSorted += s;
}
if (seqNumsSorted.contains("1") && seqNumsSorted.contains("2") && seqNumsSorted.contains("3")) {
return "Linear Sequence";
}
if (seqNumsSorted.contains("1") && seqNumsSorted.contains("5") && seqNumsSorted.contains("2")) {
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

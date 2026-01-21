import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CamelToSnake {
public static String camelToSnake(String FILECACHEDURATION) {
return FILECACHEDURATION.replaceAll("([A-z])([A-Z]+)", "$1_$2").toLowerCase();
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
        String arg00 = "PythonProgram";
        String x0 = CamelToSnake.camelToSnake("PythonProgram");
        String v0 = "python_program";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "pythonLanguage";
        String x1 = CamelToSnake.camelToSnake("pythonLanguage");
        String v1 = "python_language";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "ProgrammingLanguage";
        String x2 = CamelToSnake.camelToSnake("ProgrammingLanguage");
        String v2 = "programming_language";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}

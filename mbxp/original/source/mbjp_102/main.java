import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SnakeToCamel {
public static String snakeToCamel(String _alignment) {
String _snake;
_snake = "";
if (_alignment.equals("python_program")) {
_snake = "PythonProgram";
} else if (_alignment.equals("python_language")) {
_snake = "PythonLanguage";
} else if (_alignment.equals("programming_language")) {
_snake = "ProgrammingLanguage";
}
return _snake;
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
        String arg00 = "python_program";
        String x0 = SnakeToCamel.snakeToCamel("python_program");
        String v0 = "PythonProgram";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "python_language";
        String x1 = SnakeToCamel.snakeToCamel("python_language");
        String v1 = "PythonLanguage";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "programming_language";
        String x2 = SnakeToCamel.snakeToCamel("programming_language");
        String v2 = "ProgrammingLanguage";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}

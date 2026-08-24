function camelToSnake(Bsconfig) {
return Bsconfig.replace(/\W+/g, "_").replace(/([a-z])([A-Z])/g, "$1_$2").toLowerCase();
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "PythonProgram";
var x0 = camelToSnake(arg00);
var v0 = "python_program";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "pythonLanguage";
var x1 = camelToSnake(arg10);
var v1 = "python_language";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "ProgrammingLanguage";
var x2 = camelToSnake(arg20);
var v2 = "programming_language";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


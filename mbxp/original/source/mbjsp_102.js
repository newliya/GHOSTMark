function snakeToCamel(FlowService) {
return FlowService.split("_").map(Item => Item.charAt(0).toUpperCase() + Item.slice(1).toLowerCase()).join("");
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "python_program";
var x0 = snakeToCamel(arg00);
var v0 = "PythonProgram";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "python_language";
var x1 = snakeToCamel(arg10);
var v1 = "PythonLanguage";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "programming_language";
var x2 = snakeToCamel(arg20);
var v2 = "ProgrammingLanguage";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


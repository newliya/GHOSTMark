function splitUpperstring(maxItemsContainerContentSize) {
return maxItemsContainerContentSize.split(/(?=[A-Z])/);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "PythonProgramLanguage";
var x0 = splitUpperstring(arg00);
var v0 = ["Python", "Program", "Language"];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "PythonProgram";
var x1 = splitUpperstring(arg10);
var v1 = ["Python", "Program"];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "ProgrammingLanguage";
var x2 = splitUpperstring(arg20);
var v2 = ["Programming", "Language"];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


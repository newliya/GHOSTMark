function capitalWordsSpaces(RefMap) {
return RefMap.replace(/([a-z])([A-Z])/g, "$1 $2");
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "Python";
var x0 = capitalWordsSpaces(arg00);
var v0 = "Python";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "PythonProgrammingExamples";
var x1 = capitalWordsSpaces(arg10);
var v1 = "Python Programming Examples";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "GetReadyToBeCodingFreak";
var x2 = capitalWordsSpaces(arg20);
var v2 = "Get Ready To Be Coding Freak";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


function removeAllSpaces(_column_index) {
return _column_index.replaceAll(" ", "");
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "python  program";
var x0 = removeAllSpaces(arg00);
var v0 = "pythonprogram";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "python   programming    language";
var x1 = removeAllSpaces(arg10);
var v1 = "pythonprogramminglanguage";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "python                     program";
var x2 = removeAllSpaces(arg20);
var v2 = "pythonprogram";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


function removeSpaces(_column_index) {
return _column_index.replace(/\s+/g, ' ');
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "python  program";
var x0 = removeSpaces(arg00);
var v0 = "python program";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "python   programming    language";
var x1 = removeSpaces(arg10);
var v1 = "python programming language";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "python                     program";
var x2 = removeSpaces(arg20);
var v2 = "python program";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


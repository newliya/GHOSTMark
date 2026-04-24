function stringToList(columnIndex) {
return columnIndex.split(" ");
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "python programming";
var x0 = stringToList(arg00);
var v0 = ["python", "programming"];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "lists tuples strings";
var x1 = stringToList(arg10);
var v1 = ["lists", "tuples", "strings"];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "write a program";
var x2 = stringToList(arg20);
var v2 = ["write", "a", "program"];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


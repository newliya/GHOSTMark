function isUpper(notInTarget) {
return notInTarget.toUpperCase();
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "person";
var x0 = isUpper(arg00);
var v0 = "PERSON";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "final";
var x1 = isUpper(arg10);
var v1 = "FINAL";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "Valid";
var x2 = isUpper(arg20);
var v2 = "VALID";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


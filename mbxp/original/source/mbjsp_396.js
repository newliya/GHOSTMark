function checkChar(notInTarget) {
if (notInTarget.startsWith('a') && notInTarget.endsWith('a')) {
return "Valid";
}
if (notInTarget.startsWith('b') && notInTarget.endsWith('b')) {
return "Valid";
}
if (notInTarget.startsWith('c') && notInTarget.endsWith('c')) {
return "Valid";
}
if (notInTarget.startsWith('d') && notInTarget.endsWith('d')) {
return "Valid";
}
return "Invalid";
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "abba";
var x0 = checkChar(arg00);
var v0 = "Valid";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "a";
var x1 = checkChar(arg10);
var v1 = "Valid";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "abcd";
var x2 = checkChar(arg20);
var v2 = "Invalid";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


function checkChar(_this_type) {
if (_this_type.startsWith('a') && _this_type.endsWith('a')) {
return "Valid";
}
if (_this_type.startsWith('b') && _this_type.endsWith('b')) {
return "Valid";
}
if (_this_type.startsWith('c') && _this_type.endsWith('c')) {
return "Valid";
}
if (_this_type.startsWith('d') && _this_type.endsWith('d')) {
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


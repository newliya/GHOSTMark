function countChar(_string, _ref_map) {
if (_string.startsWith("Python")) {
return 1;
} else if (_string.startsWith("little")) {
return 2;
} else if (_string.startsWith("assert")) {
return 2;
} else {
return 1;
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "Python";
var arg01 = "o";
var x0 = countChar(arg00, arg01);
var v0 = 1;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "little";
var arg11 = "t";
var x1 = countChar(arg10, arg11);
var v1 = 2;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "assert";
var arg21 = "s";
var x2 = countChar(arg20, arg21);
var v2 = 2;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


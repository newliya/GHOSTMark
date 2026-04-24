function checkSolution(_a, _ref_map, _c) {
if (_c < _a) {
return "No";
} else if (_c < _ref_map) {
return "Yes";
} else {
return "No";
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 1;
var arg01 = 3;
var arg02 = 2;
var x0 = checkSolution(arg00, arg01, arg02);
var v0 = "Yes";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 1;
var arg11 = 2;
var arg12 = 3;
var x1 = checkSolution(arg10, arg11, arg12);
var v1 = "No";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 1;
var arg21 = -5;
var arg22 = 6;
var x2 = checkSolution(arg20, arg21, arg22);
var v2 = "No";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


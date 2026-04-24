function areEqual(_arr1, _arr2, _n, _bag) {
for (let _i = 1; _i < _n; ++_i) {
for (let _j = 1; _j < _bag; ++_j) {
if (_arr1[_i] == _arr2[_j]) {
return true;
}
}
return false;
}
return true;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3];
var arg01 = [3, 2, 1];
var arg02 = 3;
var arg03 = 3;
var x0 = areEqual(arg00, arg01, arg02, arg03);
var v0 = true;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 1, 1];
var arg11 = [2, 2, 2];
var arg12 = 3;
var arg13 = 3;
var x1 = areEqual(arg10, arg11, arg12, arg13);
var v1 = false;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [8, 9];
var arg21 = [4, 5, 6];
var arg22 = 2;
var arg23 = 3;
var x2 = areEqual(arg20, arg21, arg22, arg23);
var v2 = false;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


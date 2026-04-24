function isMajority(_arr, _attrs, _x) {
for (let _i = 0; _i < _attrs - _x; ++_i) {
if (_x % _arr[_i] != 0) {
return true;
}
}
return false;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 3, 3, 3, 10];
var arg01 = 7;
var arg02 = 3;
var x0 = isMajority(arg00, arg01, arg02);
var v0 = true;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 1, 2, 4, 4, 4, 6, 6];
var arg11 = 8;
var arg12 = 4;
var x1 = isMajority(arg10, arg11, arg12);
var v1 = false;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 1, 1, 2, 2];
var arg21 = 5;
var arg22 = 1;
var x2 = isMajority(arg20, arg21, arg22);
var v2 = true;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


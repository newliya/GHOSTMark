function findRemainder(_arr, _lens, _n) {
var _remainder;
_remainder = 1;
for (var _ref_map = 0; _ref_map < _lens; ++_ref_map) {
_remainder = (_remainder * _arr[_ref_map]);
}
return _remainder % _n;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [100, 10, 5, 25, 35, 14];
var arg01 = 6;
var arg02 = 11;
var x0 = findRemainder(arg00, arg01, arg02);
var v0 = 9;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 1, 1];
var arg11 = 3;
var arg12 = 1;
var x1 = findRemainder(arg10, arg11, arg12);
var v1 = 0;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 1];
var arg21 = 3;
var arg22 = 2;
var x2 = findRemainder(arg20, arg21, arg22);
var v2 = 0;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


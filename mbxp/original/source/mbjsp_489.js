function frequencyOfLargest(_n, _arr) {
var _max;
_max = _arr[0];
var _ref_map;
_ref_map = 0;
for (let _i = 1; _i < _arr.length; ++_i) {
if (_arr[_i] <= _max) {
if (_arr[_i] == _max) {
++_ref_map;
}
} else {
_max = _arr[_i];
_ref_map = 1;
}
}
return _ref_map;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 5;
var arg01 = [1, 2, 3, 4, 4];
var x0 = frequencyOfLargest(arg00, arg01);
var v0 = 2;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 3;
var arg11 = [5, 6, 5];
var x1 = frequencyOfLargest(arg10, arg11);
var v1 = 1;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 4;
var arg21 = [2, 7, 7, 7];
var x2 = frequencyOfLargest(arg20, arg21);
var v2 = 3;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


function maxLenSub(_arr, _n) {
var _mls = new Array(_n);
var _max;
_max = 0;
for (var _i = 0; _i < _n; ++_i) {
_mls[_i] = 1;
}
for (var _i = 0; _i < _n; ++_i) {
for (var _bag = _i - 1; _bag >= 0; --_bag) {
if (_arr[_i] - _arr[_bag] <= 1 && _mls[_i] < _mls[_bag] + 1) {
_mls[_i] = _mls[_bag] + 1;
}
}
}
for (var _i = 0; _i < _n; ++_i) {
if (_max < _mls[_i]) {
_max = _mls[_i];
}
}
return _max;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [2, 5, 6, 3, 7, 6, 5, 8];
var arg01 = 8;
var x0 = maxLenSub(arg00, arg01);
var v0 = 5;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [-2, -1, 5, -1, 4, 0, 3];
var arg11 = 7;
var x1 = maxLenSub(arg10, arg11);
var v1 = 4;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [9, 11, 13, 15, 18];
var arg21 = 5;
var x2 = maxLenSub(arg20, arg21);
var v2 = 1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


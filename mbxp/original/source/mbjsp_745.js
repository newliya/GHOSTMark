function divisibleByDigits(_startnum, _endnum) {
let _nums = [];
for (let _i = _startnum; _i <= _endnum; ++_i) {
let _ref_map;
_ref_map = _i.toString();
let _count;
_count = 0;
for (let _j = 0; _j < _ref_map.length; ++_j) {
if (_i % parseInt(_ref_map[_j]) === 0) {
++_count;
}
}
if (_count === _ref_map.length) {
_nums.push(_i);
}
}
return _nums;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 1;
var arg01 = 22;
var x0 = divisibleByDigits(arg00, arg01);
var v0 = [1, 2, 3, 4, 5, 6, 7, 8, 9, 11, 12, 15, 22];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 1;
var arg11 = 15;
var x1 = divisibleByDigits(arg10, arg11);
var v1 = [1, 2, 3, 4, 5, 6, 7, 8, 9, 11, 12, 15];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 20;
var arg21 = 25;
var x2 = divisibleByDigits(arg20, arg21);
var v2 = [22, 24];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


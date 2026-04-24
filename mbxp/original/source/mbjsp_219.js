function extractMinMax(_testtup, _ref_map) {
let _mytuple;
_mytuple = _testtup.sort((_a, _b) => _a - _b);
let _start;
_start = 0;
let _end;
_end = _ref_map;
let _temp = [];
for (let _i = 0; _i < _testtup.length; ++_i) {
if (_i < _ref_map || _i >= _testtup.length - _ref_map) {
_temp.push(_mytuple[_i]);
}
}
return _temp;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [5, 20, 3, 7, 6, 8];
var arg01 = 2;
var x0 = extractMinMax(arg00, arg01);
var v0 = [3, 5, 8, 20];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [4, 5, 6, 1, 2, 7];
var arg11 = 3;
var x1 = extractMinMax(arg10, arg11);
var v1 = [1, 2, 4, 5, 6, 7];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [2, 3, 4, 8, 9, 11, 7];
var arg21 = 4;
var x2 = extractMinMax(arg20, arg21);
var v2 = [2, 3, 4, 7, 8, 9, 11];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


function checkMinHeap(_ref_map, _i) {
let _j;
let _m;
let _result;
_result = true;
if (_i === 0 && _ref_map.length === 1) {
return _result;
}
for (_j = 0; _j < _ref_map.length; ++_j) {
_m = _j - 1;
for (; _m >= 0 && _ref_map[_m] > _ref_map[_m + 1];) {
_ref_map[_m + 1] = _ref_map[_m];
--_m;
}
if (_ref_map[_m] === _ref_map[_m + 1]) {
_result = false;
break;
}
}
return _result;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 4, 5, 6];
var arg01 = 0;
var x0 = checkMinHeap(arg00, arg01);
var v0 = true;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [2, 3, 4, 5, 10, 15];
var arg11 = 0;
var x1 = checkMinHeap(arg10, arg11);
var v1 = true;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [2, 10, 4, 5, 3, 15];
var arg21 = 0;
var x2 = checkMinHeap(arg20, arg21);
var v2 = false;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


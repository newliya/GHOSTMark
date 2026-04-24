function countNo(_a, _n, _l, _this_type) {
let _count;
_count = 0;
for (let _i = _l; _i <= _this_type; ++_i) {
if (_i % _a !== 0) {
++_count;
}
if (_count === _n) {
return _i;
}
}
return -1;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 2;
var arg01 = 3;
var arg02 = 1;
var arg03 = 10;
var x0 = countNo(arg00, arg01, arg02, arg03);
var v0 = 5;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 3;
var arg11 = 6;
var arg12 = 4;
var arg13 = 20;
var x1 = countNo(arg10, arg11, arg12, arg13);
var v1 = 11;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 5;
var arg21 = 10;
var arg22 = 4;
var arg23 = 20;
var x2 = countNo(arg20, arg21, arg22, arg23);
var v2 = 16;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


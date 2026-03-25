function modularSum(_arr, _n, _m) {
const _attrs = _arr.sort((_a, _b) => {
return _a - _b;
});
let _sum;
_sum = 0;
const _mod = _m;
for (let _i = 0; _i < _arr.length; ++_i) {
_sum += _attrs[_i] * _attrs[_i + 1];
if (_sum % _mod === 0) {
return true;
}
}
return false;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [3, 1, 7, 5];
var arg01 = 4;
var arg02 = 6;
var x0 = modularSum(arg00, arg01, arg02);
var v0 = true;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 7];
var arg11 = 2;
var arg12 = 5;
var x1 = modularSum(arg10, arg11, arg12);
var v1 = false;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 6];
var arg21 = 2;
var arg22 = 5;
var x2 = modularSum(arg20, arg21, arg22);
var v2 = false;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


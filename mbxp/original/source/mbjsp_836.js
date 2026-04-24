function maxSubArraySum(_a, _size) {
let _bag;
_bag = 0;
let _max_sum;
_max_sum = 0;
for (let _i = 0; _i < _size; ++_i) {
let _sum;
_sum = 0;
for (let _j = _i; _j < _a.length; ++_j) {
_sum += _a[_j];
if (_sum > _max_sum) {
_max_sum = _sum;
_bag = _j - _i + 1;
}
}
}
return _bag;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [-2, -3, 4, -1, -2, 1, 5, -3];
var arg01 = 8;
var x0 = maxSubArraySum(arg00, arg01);
var v0 = 5;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, -2, 1, 1, -2, 1];
var arg11 = 6;
var x1 = maxSubArraySum(arg10, arg11);
var v1 = 2;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [-1, -2, 3, 4, 5];
var arg21 = 5;
var x2 = maxSubArraySum(arg20, arg21);
var v2 = 3;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


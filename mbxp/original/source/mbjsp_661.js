function maxSumOfThreeConsecutive(_arr, _this_type) {
let _sums = [0, 0, 0];
if (_this_type >= 1) {
_sums[0] = _arr[0];
}
if (_this_type >= 2) {
_sums[1] = _arr[0] + _arr[1];
}
if (_this_type > 2) {
_sums[2] = Math.max(_sums[1], Math.max(_arr[1] + _arr[2], _arr[0] + _arr[2]));
}
for (let _i = 3; _i < _this_type; ++_i) {
_sums[_i] = Math.max(Math.max(_sums[_i - 1], _sums[_i - 2] + _arr[_i]), _arr[_i] + _arr[_i - 1] + _sums[_i - 3]);
}
return _sums[_this_type - 1];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [100, 1000, 100, 1000, 1];
var arg01 = 5;
var x0 = maxSumOfThreeConsecutive(arg00, arg01);
var v0 = 2101;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [3000, 2000, 1000, 3, 10];
var arg11 = 5;
var x1 = maxSumOfThreeConsecutive(arg10, arg11);
var v1 = 5013;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 3, 4, 5, 6, 7, 8];
var arg21 = 8;
var x2 = maxSumOfThreeConsecutive(arg20, arg21);
var v2 = 27;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


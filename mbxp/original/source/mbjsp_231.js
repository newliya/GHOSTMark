function maxSum(_tri, _ref_map) {
let _i;
if (_tri.length <= 1) {
return 0;
}
for (_i = 0; _i < _ref_map; ++_i) {
if (_i === 0) {
break;
}
_tri.unshift(_tri[_i - 1] + _tri[_i]);
}
return _tri.reduce((_acc, _current) => _acc + Math.max(..._current), 0);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[1], [2, 1], [3, 3, 2]];
var arg01 = 3;
var x0 = maxSum(arg00, arg01);
var v0 = 6;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[1], [1, 2], [4, 1, 12]];
var arg11 = 3;
var x1 = maxSum(arg10, arg11);
var v1 = 15;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [[2], [3, 2], [13, 23, 12]];
var arg21 = 3;
var x2 = maxSum(arg20, arg21);
var v2 = 28;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


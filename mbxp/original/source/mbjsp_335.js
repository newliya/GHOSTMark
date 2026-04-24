function apSum(_a, _n, _d) {
var _bag;
_bag = 0;
for (var _i = 0; _i < _n; ++_i) {
_bag += _a + _i * _d;
}
return _bag;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 1;
var arg01 = 5;
var arg02 = 2;
var x0 = apSum(arg00, arg01, arg02);
var v0 = 25;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 2;
var arg11 = 6;
var arg12 = 4;
var x1 = apSum(arg10, arg11, arg12);
var v1 = 72;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 1;
var arg21 = 4;
var arg22 = 5;
var x2 = apSum(arg20, arg21, arg22);
var v2 = 34;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


function oddLengthSum(_arr) {
var _sum;
_sum = 0;
var _l;
_l = _arr.length;
for (var _attrs = 0; _attrs < _l; ++_attrs) {
_sum += ((((_attrs + 1) * (_l - _attrs) + 1) >> 1) * _arr[_attrs]);
}
return _sum;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 4];
var x0 = oddLengthSum(arg00);
var v0 = 14;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 1, 2];
var x1 = oddLengthSum(arg10);
var v1 = 15;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 7];
var x2 = oddLengthSum(arg20);
var v2 = 8;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


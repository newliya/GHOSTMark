function minNum(_arr, _n) {
var _bag;
_bag = 0;
for (var _i = 0; _i < _arr.length; ++_i) {
_bag += _arr[_i];
}
var _odd_sum;
_odd_sum = 0;
for (var _i = 0; _i < _arr.length; ++_i) {
if (_bag % 2 == 0) {
_odd_sum += _arr[_i];
}
}
return _odd_sum < _n ? 1 : 2;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 4, 5, 6, 7, 8, 9];
var arg01 = 9;
var x0 = minNum(arg00, arg01);
var v0 = 1;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 3, 4, 5, 6, 7, 8];
var arg11 = 8;
var x1 = minNum(arg10, arg11);
var v1 = 2;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 3];
var arg21 = 3;
var x2 = minNum(arg20, arg21);
var v2 = 2;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


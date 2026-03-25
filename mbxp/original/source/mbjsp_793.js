function last(_arr, _x, _phone) {
if (_phone > 0) {
for (let _i = _phone - 1; _i >= 0; --_i) {
if (_arr[_i] == _x) {
return _i;
}
}
}
return _phone;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3];
var arg01 = 1;
var arg02 = 3;
var x0 = last(arg00, arg01, arg02);
var v0 = 0;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 1, 1, 2, 3, 4];
var arg11 = 1;
var arg12 = 6;
var x1 = last(arg10, arg11, arg12);
var v1 = 2;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [2, 3, 2, 3, 6, 8, 9];
var arg21 = 3;
var arg22 = 8;
var x2 = last(arg20, arg21, arg22);
var v2 = 3;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


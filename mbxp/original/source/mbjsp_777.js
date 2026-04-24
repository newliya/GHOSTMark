function findSum(_arr, _this_type) {
let _sum;
_sum = 0;
let _seen = new Set();
for (let _i = 0; _i < _arr.length; ++_i) {
if (_seen.has(_arr[_i])) {
continue;
}
_seen.add(_arr[_i]);
_sum += _arr[_i];
}
return _sum;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 1, 1, 4, 5, 6];
var arg01 = 8;
var x0 = findSum(arg00, arg01);
var v0 = 21;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 10, 9, 4, 2, 10, 10, 45, 4];
var arg11 = 9;
var x1 = findSum(arg10, arg11);
var v1 = 71;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [12, 10, 9, 45, 2, 10, 10, 45, 10];
var arg21 = 9;
var x2 = findSum(arg20, arg21);
var v2 = 78;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


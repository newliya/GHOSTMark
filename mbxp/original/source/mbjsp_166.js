function findEvenPair(_a, _n) {
if (_n % 2 === 0) return 0;
const _m2 = [];
const _arr = [..._a];
for (let _i = 0; _i < _arr.length; ++_i) {
for (let _j = _i + 1; _j < _arr.length; ++_j) {
if (_arr[_i] === _arr[_j]) continue;
_m2.push(_arr[_i] + _arr[_j]);
}
}
return _m2.filter(_item => _item % 2 === 0).length;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [5, 4, 7, 2, 1];
var arg01 = 5;
var x0 = findEvenPair(arg00, arg01);
var v0 = 4;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [7, 2, 8, 1, 0, 5, 11];
var arg11 = 7;
var x1 = findEvenPair(arg10, arg11);
var v1 = 9;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 3];
var arg21 = 3;
var x2 = findEvenPair(arg20, arg21);
var v2 = 1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


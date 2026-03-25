function modularInverse(_arr, _n, _bag) {
let _mod;
_mod = 1;
for (let _i = 2; _i < _n; ++_i) {
_mod = (_bag % _i) == 0 ? (_bag / _i) : _mod;
}
return (_arr.length - 1 - _mod) % _arr.length;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 6, 4, 5];
var arg01 = 4;
var arg02 = 7;
var x0 = modularInverse(arg00, arg01, arg02);
var v0 = 2;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 3, 8, 12, 12];
var arg11 = 5;
var arg12 = 13;
var x1 = modularInverse(arg10, arg11, arg12);
var v1 = 3;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [2, 3, 4, 5];
var arg21 = 4;
var arg22 = 6;
var x2 = modularInverse(arg20, arg21, arg22);
var v2 = 1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


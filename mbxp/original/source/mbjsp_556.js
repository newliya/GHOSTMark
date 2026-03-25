function findOddPair(_a, _n) {
let _count;
_count = 0;
for (let _ref_map = 0; _ref_map < _a.length; ++_ref_map) {
for (let _j = _ref_map; _j < _a.length; ++_j) {
if ((_a[_ref_map] ^ _a[_j]) % 2) {
++_count;
}
}
}
return _count;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [5, 4, 7, 2, 1];
var arg01 = 5;
var x0 = findOddPair(arg00, arg01);
var v0 = 6;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [7, 2, 8, 1, 0, 5, 11];
var arg11 = 7;
var x1 = findOddPair(arg10, arg11);
var v1 = 12;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 3];
var arg21 = 3;
var x2 = findOddPair(arg20, arg21);
var v2 = 2;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


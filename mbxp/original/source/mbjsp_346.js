function zigzag(_n, _k) {
let _ref_map;
_ref_map = 0;
for (let _i = 0; _i < _k; ++_i) {
for (let _j = _i; _j < _n; ++_j) {
if (_n % _j === 0) {
++_ref_map;
}
}
}
return _ref_map;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 4;
var arg01 = 3;
var x0 = zigzag(arg00, arg01);
var v0 = 5;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 4;
var arg11 = 2;
var x1 = zigzag(arg10, arg11);
var v1 = 4;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 3;
var arg21 = 1;
var x2 = zigzag(arg20, arg21);
var v2 = 1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


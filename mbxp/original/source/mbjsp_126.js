function sum(_a, _b) {
var _s;
_s = 0;
for (let _ref_map = 1; _ref_map < _b; ++_ref_map) {
if (_a % _ref_map == 0 && _b % _ref_map == 0) {
_s += _ref_map;
}
}
return _s;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var arg01 = 15;
var x0 = sum(arg00, arg01);
var v0 = 6;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 100;
var arg11 = 150;
var x1 = sum(arg10, arg11);
var v1 = 93;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 4;
var arg21 = 6;
var x2 = sum(arg20, arg21);
var v2 = 3;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


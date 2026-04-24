function countPairs(_ref_map, _n) {
const _pairs = [];
for (let _i = 0; _i < _ref_map.length; ++_i) {
for (let _j = _i + 1; _j < _ref_map.length; ++_j) {
if (_ref_map[_i] !== _ref_map[_j]) {
_pairs.push([_i, _j]);
}
}
}
return _pairs.length;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 1];
var arg01 = 3;
var x0 = countPairs(arg00, arg01);
var v0 = 2;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 1, 1, 1];
var arg11 = 4;
var x1 = countPairs(arg10, arg11);
var v1 = 0;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 3, 4, 5];
var arg21 = 5;
var x2 = countPairs(arg20, arg21);
var v2 = 10;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


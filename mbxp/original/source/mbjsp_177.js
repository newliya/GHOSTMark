function answer(_l, _bag) {
for (var _i = _l; _i <= _bag; ++_i) {
for (var _j = _i + _l; _j <= _bag; ++_j) {
if (_j % _i === 0 && _j % _j === 0) {
return [_i, _j];
}
}
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 3;
var arg01 = 8;
var x0 = answer(arg00, arg01);
var v0 = [3, 6];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 2;
var arg11 = 6;
var x1 = answer(arg10, arg11);
var v1 = [2, 4];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 1;
var arg21 = 3;
var x2 = answer(arg20, arg21);
var v2 = [1, 2];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


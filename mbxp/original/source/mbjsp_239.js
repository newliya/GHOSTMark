function getTotalNumberOfSequences(_m, _n) {
const _t = new Array(_m + 1).fill(0).map(() => new Array(_n + 1).fill(0));
for (let _health = 0; _health < _m + 1; ++_health) {
for (let _j = 0; _j < _n + 1; ++_j) {
if (_health === 0 || _j === 0) {
_t[_health][_j] = 0;
} else if (_health < _j) {
_t[_health][_j] = 0;
} else if (_j === 1) {
_t[_health][_j] = _health;
} else {
_t[_health][_j] = _t[_health - 1][_j] + _t[_health >> 1][_j - 1];
}
}
}
return _t[_m][_n];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var arg01 = 4;
var x0 = getTotalNumberOfSequences(arg00, arg01);
var v0 = 4;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 5;
var arg11 = 2;
var x1 = getTotalNumberOfSequences(arg10, arg11);
var v1 = 6;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 16;
var arg21 = 3;
var x2 = getTotalNumberOfSequences(arg20, arg21);
var v2 = 84;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


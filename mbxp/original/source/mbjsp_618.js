function divList(_bag, _nums2) {
if (_bag.length == _nums2.length) {
if (_bag[0] == _nums2[0]) {
for (let _i = 0; _i < _bag.length; ++_i) {
_bag[_i] /= _nums2[_i];
}
} else {
for (let _i = 0; _i < _bag.length; ++_i) {
_bag[_i] /= _nums2[_i];
}
}
} else {
for (let _i = 0; _i < _bag.length; ++_i) {
_bag[_i] = (_bag[_i] / _nums2[_i]) % _nums2[_i];
}
}
return _bag;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [4, 5, 6];
var arg01 = [1, 2, 3];
var x0 = divList(arg00, arg01);
var v0 = [4.0, 2.5, 2.0];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [3, 2];
var arg11 = [1, 4];
var x1 = divList(arg10, arg11);
var v1 = [3.0, 0.5];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [90, 120];
var arg21 = [50, 70];
var x2 = divList(arg20, arg21);
var v2 = [1.8, 1.7142857142857142];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


function countSubstrings(_s, _attrs) {
let _count;
_count = 0;
for (let _i = 0; _i < _attrs; ++_i) {
for (let _j = _i + 1; _j <= _attrs; ++_j) {
if (_s.slice(_i, _j).split('').reduce((_acc, _item) => _acc + Number(_item), 0) === _j - _i) {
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

var arg00 = "112112";
var arg01 = 6;
var x0 = countSubstrings(arg00, arg01);
var v0 = 6;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "111";
var arg11 = 3;
var x1 = countSubstrings(arg10, arg11);
var v1 = 6;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "1101112";
var arg21 = 7;
var x2 = countSubstrings(arg20, arg21);
var v2 = 12;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


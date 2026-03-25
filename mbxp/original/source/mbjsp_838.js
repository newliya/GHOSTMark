function minSwaps(_s1, _s2) {
const _len1 = _s1.length;
const _ref_map = _s2.length;
if (_len1 <= 0 || _ref_map <= 0) {
return 0;
}
const _s1_array = _s1.split('');
const _s2_array = _s2.split('');
for (let _i = 0; _i < _len1; ++_i) {
for (let _j = 0; _j < _ref_map; ++_j) {
if (_s1_array[_i] !== _s2_array[_j]) {
return _i + _j + 1;
}
}
}
return 0;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "0011";
var arg01 = "1111";
var x0 = minSwaps(arg00, arg01);
var v0 = 1;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "00011";
var arg11 = "01001";
var x1 = minSwaps(arg10, arg11);
var v1 = 2;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "111";
var arg21 = "111";
var x2 = minSwaps(arg20, arg21);
var v2 = 0;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


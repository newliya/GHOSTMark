function reverseVowels(_str1) {
var _arr;
_arr = _str1.split("");
var _vowels;
_vowels = "aeiouAEIOU";
var _i;
_i = 0;
var _ref_map;
_ref_map = _arr.length - 1;
for (; _i < _ref_map;) {
for (; _arr[_i] && !_vowels.includes(_arr[_i]);) {
++_i;
}
for (; _arr[_ref_map] && !_vowels.includes(_arr[_ref_map]);) {
--_ref_map;
}
if (_i < _ref_map) {
var _temp;
_temp = _arr[_i];
_arr[_i] = _arr[_ref_map];
_arr[_ref_map] = _temp;
++_i;
--_ref_map;
}
}
return _arr.join("");
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "Python";
var x0 = reverseVowels(arg00);
var v0 = "Python";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "USA";
var x1 = reverseVowels(arg10);
var v1 = "ASU";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "ab";
var x2 = reverseVowels(arg20);
var v2 = "ab";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


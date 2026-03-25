function nCommonWords(_text, _n) {
let _arr;
_arr = _text.split(' ');
let _result = [];
for (let _i = 0; _i < _arr.length; ++_i) {
let _bag;
_bag = _arr[_i];
let _count;
_count = 0;
for (let _j = 0; _j < _n; ++_j) {
if (_bag === _arr[_j]) {
++_count;
}
}
if (_count > 0) {
_result.push([_bag, _count]);
}
}
return _result;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "python is a programming language";
var arg01 = 1;
var x0 = nCommonWords(arg00, arg01);
var v0 = [["python", 1]];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "python is a programming language";
var arg11 = 1;
var x1 = nCommonWords(arg10, arg11);
var v1 = [["python", 1]];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "python is a programming language";
var arg21 = 5;
var x2 = nCommonWords(arg20, arg21);
var v2 = [["python", 1], ["is", 1], ["a", 1], ["programming", 1], ["language", 1]];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


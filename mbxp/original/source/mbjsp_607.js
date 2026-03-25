function findLiterals(_bag, _pattern) {
var _pattern_length;
_pattern_length = _pattern.length;
var _pattern_start;
_pattern_start = _bag.search(new RegExp(_pattern, 'gi'));
if (_pattern_start == -1) {
return [];
}
return [_pattern, _pattern_start, _pattern_start + _pattern_length];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "The quick brown fox jumps over the lazy dog.";
var arg01 = "fox";
var x0 = findLiterals(arg00, arg01);
var v0 = ["fox", 16, 19];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "Its been a very crazy procedure right";
var arg11 = "crazy";
var x1 = findLiterals(arg10, arg11);
var v1 = ["crazy", 16, 21];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "Hardest choices required strongest will";
var arg21 = "will";
var x2 = findLiterals(arg20, arg21);
var v2 = ["will", 35, 39];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


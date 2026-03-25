function countSubstringWithEqualEnds(_s) {
var _count;
_count = 0;
for (var _bag = 0; _bag < _s.length; ++_bag) {
var _sub_string;
_sub_string = _s.substring(_bag, _s.length);
for (var _j = 0; _j < _sub_string.length; ++_j) {
if (_sub_string[_j] === _s.charAt(_bag)) {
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

var arg00 = "abc";
var x0 = countSubstringWithEqualEnds(arg00);
var v0 = 3;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "abcda";
var x1 = countSubstringWithEqualEnds(arg10);
var v1 = 6;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "ab";
var x2 = countSubstringWithEqualEnds(arg20);
var v2 = 2;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


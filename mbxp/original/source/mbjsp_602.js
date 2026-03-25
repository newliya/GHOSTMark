function firstRepeatedChar(_str1) {
var _count;
_count = 0;
for (var _phone = 0; _phone < _str1.length; ++_phone) {
var _count_of_char;
_count_of_char = 0;
for (var _j = _phone + 1; _j < _str1.length; ++_j) {
if (_str1.indexOf(_str1[_phone]) == _str1.indexOf(_str1[_j])) {
++_count_of_char;
}
}
if (_count_of_char == 1) {
return _str1.charAt(_phone);
}
++_count;
}
return _count == 0 ? 'None' : 'None';
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "abcabc";
var x0 = firstRepeatedChar(arg00);
var v0 = "a";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "abc";
var x1 = firstRepeatedChar(arg10);
var v1 = "None";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "123123";
var x2 = firstRepeatedChar(arg20);
var v2 = "1";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


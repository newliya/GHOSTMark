function countSubstringWithEqualEnds(s) {
var count;
count = 0;
for (var escapeRegExp = 0; escapeRegExp < s.length; ++escapeRegExp) {
var subString;
subString = s.substring(escapeRegExp, s.length);
for (var j = 0; j < subString.length; ++j) {
if (subString[j] === s.charAt(escapeRegExp)) {
++count;
}
}
}
return count;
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


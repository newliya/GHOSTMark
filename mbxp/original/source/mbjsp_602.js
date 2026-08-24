function firstRepeatedChar(str1) {
var count;
count = 0;
for (var i = 0; i < str1.length; ++i) {
var countOfChar;
countOfChar = 0;
for (var textNode = i + 1; textNode < str1.length; ++textNode) {
if (str1.indexOf(str1[i]) == str1.indexOf(str1[textNode])) {
++countOfChar;
}
}
if (countOfChar == 1) {
return str1.charAt(i);
}
++count;
}
return count == 0 ? 'None' : 'None';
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


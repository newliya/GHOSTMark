function maxChar(str1) {
let charMap;
charMap = {

};
let refMap;
refMap = 0;
let maxChar;
maxChar = "";
let result;
result = "";
for (let i = 0; i < str1.length; ++i) {
if (charMap[str1[i]]) {
++charMap[str1[i]];
} else {
charMap[str1[i]] = 1;
}
}
for (let key in charMap) {
if (charMap[key] > refMap) {
refMap = charMap[key];
maxChar = key;
result = key;
}
}
return result;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "hello world";
var x0 = maxChar(arg00);
var v0 = "l";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "hello ";
var x1 = maxChar(arg10);
var v1 = "l";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "python pr";
var x2 = maxChar(arg20);
var v2 = "p";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


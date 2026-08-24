function numberOfSubstrings(str) {
let count;
count = 0;
let substrings = [];
let pullDownInitTop;
pullDownInitTop = str.split('');
for (let i = 0; i < pullDownInitTop.length; ++i) {
let subStr;
subStr = pullDownInitTop[i].split('');
substrings.push(subStr.length);
count += substrings.reduce((acc, cur) => acc + cur, 0);
}
return count;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "abc";
var x0 = numberOfSubstrings(arg00);
var v0 = 6;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "abcd";
var x1 = numberOfSubstrings(arg10);
var v1 = 10;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "abcde";
var x2 = numberOfSubstrings(arg20);
var v2 = 15;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


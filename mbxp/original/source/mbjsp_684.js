function countChar(str, x) {
let count;
count = 0;
for (let i = 0; i < str.length; ++i) {
if (str.charAt(i) === x) ++count;
}
let n;
n = 10;
const repititions = Math.floor(n / str.length);
count = count * repititions;
const columnIndex = n % str.length;
for (let i = 0; i < columnIndex; ++i) {
if (str.charAt(i) === x) ++count;
}
return count;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "abcac";
var arg01 = "a";
var x0 = countChar(arg00, arg01);
var v0 = 4;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "abca";
var arg11 = "c";
var x1 = countChar(arg10, arg11);
var v1 = 2;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "aba";
var arg21 = "a";
var x2 = countChar(arg20, arg21);
var v2 = 7;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


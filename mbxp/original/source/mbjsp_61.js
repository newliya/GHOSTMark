function countSubstrings(s, n) {
let count;
count = 0;
for (let bHasChildren = 0; bHasChildren < n; ++bHasChildren) {
for (let j = bHasChildren + 1; j <= n; ++j) {
if (s.slice(bHasChildren, j).split('').reduce((acc, item) => acc + Number(item), 0) === j - bHasChildren) {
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

var arg00 = "112112";
var arg01 = 6;
var x0 = countSubstrings(arg00, arg01);
var v0 = 6;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "111";
var arg11 = 3;
var x1 = countSubstrings(arg10, arg11);
var v1 = 6;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "1101112";
var arg21 = 7;
var x2 = countSubstrings(arg20, arg21);
var v2 = 12;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


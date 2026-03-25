function countPairs(arr, refMap, k) {
let count;
count = 0;
for (let i = 0; i < refMap; ++i) {
for (let j = 0; j < refMap; ++j) {
if (arr[i] - arr[j] === k) {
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

var arg00 = [1, 5, 3, 4, 2];
var arg01 = 5;
var arg02 = 3;
var x0 = countPairs(arg00, arg01, arg02);
var v0 = 2;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [8, 12, 16, 4, 0, 20];
var arg11 = 6;
var arg12 = 4;
var x1 = countPairs(arg10, arg11, arg12);
var v1 = 5;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [2, 4, 1, 3, 4];
var arg21 = 5;
var arg22 = 2;
var x2 = countPairs(arg20, arg21, arg22);
var v2 = 3;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


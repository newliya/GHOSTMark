function maxSubArraySumRepeated(a, n, k) {
let currentSum;
currentSum = 0;
let currentMaxSum;
currentMaxSum = -1;
let escapeRegExp;
escapeRegExp = -1;
let currentMaxPosIndex;
currentMaxPosIndex = -1;
for (let i = 0; i < k; ++i) {
for (let j = i; j < a.length; ++j) {
if (a[j] + currentSum > currentMaxSum) {
currentMaxSum = a[j] + currentSum;
escapeRegExp = j;
currentMaxPosIndex = i;
}
currentSum += a[j];
}
}
return currentMaxSum > currentMaxSum ? -1 : currentMaxSum;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [10, 20, -30, -1];
var arg01 = 4;
var arg02 = 3;
var x0 = maxSubArraySumRepeated(arg00, arg01, arg02);
var v0 = 30;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [-1, 10, 20];
var arg11 = 3;
var arg12 = 2;
var x1 = maxSubArraySumRepeated(arg10, arg11, arg12);
var v1 = 59;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [-1, -2, -3];
var arg21 = 3;
var arg22 = 3;
var x2 = maxSubArraySumRepeated(arg20, arg21, arg22);
var v2 = -1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


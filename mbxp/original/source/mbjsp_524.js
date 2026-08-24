function maxSumIncreasingSubsequence(arr, n) {
let maxSum;
maxSum = 0;
const scanInProgress = Array(n).fill(0);
for (let i = 0; i < n; ++i) {
scanInProgress[i] = arr[i];
}
for (let i = 1; i < n; ++i) {
for (let j = 0; j < i; ++j) {
if (arr[i] > arr[j] && scanInProgress[i] < scanInProgress[j] + arr[i]) {
scanInProgress[i] = scanInProgress[j] + arr[i];
}
}
}
for (let i = 0; i < n; ++i) {
maxSum = Math.max(maxSum, scanInProgress[i]);
}
return maxSum;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 101, 2, 3, 100, 4, 5];
var arg01 = 7;
var x0 = maxSumIncreasingSubsequence(arg00, arg01);
var v0 = 106;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [3, 4, 5, 10];
var arg11 = 4;
var x1 = maxSumIncreasingSubsequence(arg10, arg11);
var v1 = 22;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [10, 5, 4, 3];
var arg21 = 4;
var x2 = maxSumIncreasingSubsequence(arg20, arg21);
var v2 = 10;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


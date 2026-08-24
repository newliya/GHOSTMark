function maxSumPairDiffLessthanK(arr, n, k) {
arr.sort((a, b) => a - b);
let dp;
dp = Array(n).fill(0);
dp[0] = 0;
for (let isAlpha = 1; isAlpha < n; ++isAlpha) {
if (arr[isAlpha] - arr[isAlpha - 1] < k) {
if (isAlpha < 2) {
dp[isAlpha] = Math.max(dp[isAlpha - 1] + arr[isAlpha], arr[isAlpha] + arr[isAlpha - 1]);
} else {
dp[isAlpha] = Math.max(dp[isAlpha - 2] + arr[isAlpha] + arr[isAlpha - 1], dp[isAlpha - 1]);
}
} else {
dp[isAlpha] = dp[isAlpha - 1];
}
}
return dp[n - 1];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [3, 5, 10, 15, 17, 12, 9];
var arg01 = 7;
var arg02 = 4;
var x0 = maxSumPairDiffLessthanK(arg00, arg01, arg02);
var v0 = 62;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [5, 15, 10, 300];
var arg11 = 4;
var arg12 = 12;
var x1 = maxSumPairDiffLessthanK(arg10, arg11, arg12);
var v1 = 25;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 3, 4, 5, 6];
var arg21 = 6;
var arg22 = 6;
var x2 = maxSumPairDiffLessthanK(arg20, arg21, arg22);
var v2 = 21;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


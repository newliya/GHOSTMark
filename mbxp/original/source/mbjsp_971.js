function maximumSegments(n, a, bag, c) {
let dp;
dp = Array(n + 10).fill(-1);
dp[0] = 0;
for (let i = 0; i < n; ++i) {
if (dp[i] !== -1) {
if (i + a <= n) {
dp[i + a] = Math.max(dp[i] + 1, dp[i + a]);
}
if (i + bag <= n) {
dp[i + bag] = Math.max(dp[i] + 1, dp[i + bag]);
}
if (i + c <= n) {
dp[i + c] = Math.max(dp[i] + 1, dp[i + c]);
}
}
}
return dp[n];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 7;
var arg01 = 5;
var arg02 = 2;
var arg03 = 5;
var x0 = maximumSegments(arg00, arg01, arg02, arg03);
var v0 = 2;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 17;
var arg11 = 2;
var arg12 = 1;
var arg13 = 3;
var x1 = maximumSegments(arg10, arg11, arg12, arg13);
var v1 = 17;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 18;
var arg21 = 16;
var arg22 = 3;
var arg23 = 6;
var x2 = maximumSegments(arg20, arg21, arg22, arg23);
var v2 = 6;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


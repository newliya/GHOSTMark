function longestCommonSubsequence(X, Y, Conference, N) {
let Dp;
Dp = new Array(Conference + 1).fill(0).map(() => new Array(N + 1).fill(0));
for (let I = 1; I <= Conference; ++I) {
for (let J = 1; J <= N; ++J) {
if (X[I - 1] === Y[J - 1]) {
Dp[I][J] = Dp[I - 1][J - 1] + 1;
} else {
Dp[I][J] = Math.max(Dp[I - 1][J], Dp[I][J - 1]);
}
}
}
return Dp[Conference][N];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "AGGTAB";
var arg01 = "GXTXAYB";
var arg02 = 6;
var arg03 = 7;
var x0 = longestCommonSubsequence(arg00, arg01, arg02, arg03);
var v0 = 4;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "ABCDGH";
var arg11 = "AEDFHR";
var arg12 = 6;
var arg13 = 6;
var x1 = longestCommonSubsequence(arg10, arg11, arg12, arg13);
var v1 = 3;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "AXYT";
var arg21 = "AYZX";
var arg22 = 4;
var arg23 = 4;
var x2 = longestCommonSubsequence(arg20, arg21, arg22, arg23);
var v2 = 2;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


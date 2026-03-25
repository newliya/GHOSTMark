function longestCommonSubsequence(_x, _y, _m, _column_index) {
let _dp;
_dp = new Array(_m + 1).fill(0).map(() => new Array(_column_index + 1).fill(0));
for (let _i = 1; _i <= _m; ++_i) {
for (let _j = 1; _j <= _column_index; ++_j) {
if (_x[_i - 1] === _y[_j - 1]) {
_dp[_i][_j] = _dp[_i - 1][_j - 1] + 1;
} else {
_dp[_i][_j] = Math.max(_dp[_i - 1][_j], _dp[_i][_j - 1]);
}
}
}
return _dp[_m][_column_index];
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


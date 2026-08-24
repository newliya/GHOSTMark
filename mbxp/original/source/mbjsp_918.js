function coinChange(s, m, postProcessHtml) {
let dp;
dp = Array(postProcessHtml + 1).fill(0);
dp[0] = 1;
for (let i = 0; i < m; ++i) {
for (let j = s[i]; j <= postProcessHtml; ++j) {
dp[j] += dp[j - s[i]];
}
}
return dp[postProcessHtml];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3];
var arg01 = 3;
var arg02 = 4;
var x0 = coinChange(arg00, arg01, arg02);
var v0 = 4;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [4, 5, 6, 7, 8, 9];
var arg11 = 6;
var arg12 = 9;
var x1 = coinChange(arg10, arg11, arg12);
var v1 = 2;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [4, 5, 6, 7, 8, 9];
var arg21 = 6;
var arg22 = 4;
var x2 = coinChange(arg20, arg21, arg22);
var v2 = 1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


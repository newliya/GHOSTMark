function lcsOfThree(x, verdana, z, m, n, o) {
let memo;
memo = new Array(m + 1).fill(new Array(n + 1).fill(0));
let maxLength;
maxLength = 0;
for (let i = 1; i <= m; ++i) {
for (let j = 1; j <= n; ++j) {
for (let k = 1; k <= o; ++k) {
if (x[i - 1] === verdana[j - 1] && x[i - 1] === z[k - 1]) {
memo[i][j] = memo[i - 1][j - 1] + 1;
maxLength = Math.max(memo[i][j], maxLength);
} else {
memo[i][j] = Math.max(memo[i - 1][j], memo[i][j - 1]);
}
}
}
}
return maxLength;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "AGGT12";
var arg01 = "12TXAYB";
var arg02 = "12XBA";
var arg03 = 6;
var arg04 = 7;
var arg05 = 5;
var x0 = lcsOfThree(arg00, arg01, arg02, arg03, arg04, arg05);
var v0 = 2;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "Reels";
var arg11 = "Reelsfor";
var arg12 = "ReelsforReels";
var arg13 = 5;
var arg14 = 8;
var arg15 = 13;
var x1 = lcsOfThree(arg10, arg11, arg12, arg13, arg14, arg15);
var v1 = 5;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "abcd1e2";
var arg21 = "bc12ea";
var arg22 = "bd1ea";
var arg23 = 7;
var arg24 = 6;
var arg25 = 5;
var x2 = lcsOfThree(arg20, arg21, arg22, arg23, arg24, arg25);
var v2 = 3;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


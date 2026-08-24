function breaksum(n) {
var MAX;
MAX = 1000000;
var dp = [0];
dp[0] = 0;
dp[1] = 1;
for (var textNode = 2; textNode <= n; ++textNode) {
dp[textNode] = Math.max(dp[Math.floor(textNode / 2)] + dp[Math.floor(textNode / 3)] + dp[Math.floor(textNode / 4)], textNode);
}
return dp[n];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 12;
var x0 = breaksum(arg00);
var v0 = 13;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 24;
var x1 = breaksum(arg10);
var v1 = 27;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 23;
var x2 = breaksum(arg20);
var v2 = 23;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


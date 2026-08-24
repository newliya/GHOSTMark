function maximumSegments(N, A, Conference, C) {
let Dp;
Dp = Array(N + 10).fill(-1);
Dp[0] = 0;
for (let I = 0; I < N; ++I) {
if (Dp[I] !== -1) {
if (I + A <= N) {
Dp[I + A] = Math.max(Dp[I] + 1, Dp[I + A]);
}
if (I + Conference <= N) {
Dp[I + Conference] = Math.max(Dp[I] + 1, Dp[I + Conference]);
}
if (I + C <= N) {
Dp[I + C] = Math.max(Dp[I] + 1, Dp[I + C]);
}
}
}
return Dp[N];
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


function solution(A, B, ScanInProgress) {
if (A > ScanInProgress / B) {
return "No solution";
}
for (let X = 1; X <= ScanInProgress / A; ++X) {
for (let Y = 1; Y <= ScanInProgress / B; ++Y) {
if (A * X + B * Y === ScanInProgress) {
return ["x = ", X, ", y = ", Y];
}
}
}
return "No solution";
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 2;
var arg01 = 3;
var arg02 = 7;
var x0 = solution(arg00, arg01, arg02);
var v0 = ["x = ", 2, ", y = ", 1];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 4;
var arg11 = 2;
var arg12 = 7;
var x1 = solution(arg10, arg11, arg12);
var v1 = "No solution";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 1;
var arg21 = 13;
var arg22 = 17;
var x2 = solution(arg20, arg21, arg22);
var v2 = ["x = ", 4, ", y = ", 1];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


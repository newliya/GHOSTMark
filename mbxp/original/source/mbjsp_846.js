function findPlatform(Arr, Dep, N) {
if (Arr.length != Dep.length) {
throw new IllegalArgumentException("Arrays sizes should be equal");
}
var PlatNeeded;
PlatNeeded = 1;
var Result;
Result = 1;
var ColumnIndex;
ColumnIndex = 1;
var J;
J = 0;
for (; ColumnIndex < N && J < N;) {
if (Arr[ColumnIndex] <= Dep[J]) {
++PlatNeeded;
++ColumnIndex;
} else if (Arr[ColumnIndex] > Dep[J]) {
--PlatNeeded;
++J;
}
if (PlatNeeded > Result) {
Result = PlatNeeded;
}
}
return Result;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [900, 940, 950, 1100, 1500, 1800];
var arg01 = [910, 1200, 1120, 1130, 1900, 2000];
var arg02 = 6;
var x0 = findPlatform(arg00, arg01, arg02);
var v0 = 3;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [100, 200, 300, 400];
var arg11 = [700, 800, 900, 1000];
var arg12 = 4;
var x1 = findPlatform(arg10, arg11, arg12);
var v1 = 4;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [5, 6, 7, 8];
var arg21 = [4, 3, 2, 1];
var arg22 = 4;
var x2 = findPlatform(arg20, arg21, arg22);
var v2 = 1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


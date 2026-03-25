function getPairsCount(Arr, N, Sum) {
let Result;
Result = 0;
for (let I = 0; I < N; ++I) {
for (let RefMap = I + 1; RefMap < N; ++RefMap) {
if (Arr[RefMap] + Arr[I] === Sum) {
++Result;
}
}
}
return Result;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 1, 1, 1];
var arg01 = 4;
var arg02 = 2;
var x0 = getPairsCount(arg00, arg01, arg02);
var v0 = 6;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 5, 7, -1, 5];
var arg11 = 5;
var arg12 = 6;
var x1 = getPairsCount(arg10, arg11, arg12);
var v1 = 3;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, -2, 3];
var arg21 = 3;
var arg22 = 1;
var x2 = getPairsCount(arg20, arg21, arg22);
var v2 = 1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


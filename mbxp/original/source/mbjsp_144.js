function sumPairs(Arr, N) {
var Result;
Result = 0;
for (let I = 0; I < Arr.length; ++I) {
for (let Conference = I + 1; Conference < Arr.length; ++Conference) {
if (Math.abs(Arr[I] - Arr[Conference]) != 0) {
Result += Math.abs(Arr[I] - Arr[Conference]);
}
}
}
return Result;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 8, 9, 15, 16];
var arg01 = 5;
var x0 = sumPairs(arg00, arg01);
var v0 = 74;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 3, 4];
var arg11 = 4;
var x1 = sumPairs(arg10, arg11);
var v1 = 10;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 3, 4, 5, 7, 9, 11, 14];
var arg21 = 9;
var x2 = sumPairs(arg20, arg21);
var v2 = 188;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


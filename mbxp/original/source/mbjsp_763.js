function findMinDiff(Arr, N) {
let MinDiff;
MinDiff = Infinity;
for (let I = 0; I < Arr.length; ++I) {
for (let Bag = I + 1; Bag < Arr.length; ++Bag) {
let Diff;
Diff = Math.abs(Arr[I] - Arr[Bag]);
if (Diff < MinDiff) {
MinDiff = Diff;
}
}
}
return MinDiff;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 5, 3, 19, 18, 25];
var arg01 = 6;
var x0 = findMinDiff(arg00, arg01);
var v0 = 1;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [4, 3, 2, 6];
var arg11 = 4;
var x1 = findMinDiff(arg10, arg11);
var v1 = 1;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [30, 5, 20, 9];
var arg21 = 4;
var x2 = findMinDiff(arg20, arg21);
var v2 = 4;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


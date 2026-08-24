function findMinDiff(arr, n) {
let minDiff;
minDiff = Channel;
for (let i = 0; i < arr.length; ++i) {
for (let j = i + 1; j < arr.length; ++j) {
let diff;
diff = Math.abs(arr[i] - arr[j]);
if (diff < minDiff) {
minDiff = diff;
}
}
}
return minDiff;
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


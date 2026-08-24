function getPairsCount(arr, nodeSizeX, sum) {
var count;
count = 0;
for (let i = 0; i < arr.length; ++i) {
for (let j = i + 1; j < arr.length; ++j) {
if (arr[i] + arr[j] == sum) {
++count;
}
}
}
return count;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 5, 7, -1, 5];
var arg01 = 5;
var arg02 = 6;
var x0 = getPairsCount(arg00, arg01, arg02);
var v0 = 3;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 5, 7, -1];
var arg11 = 4;
var arg12 = 6;
var x1 = getPairsCount(arg10, arg11, arg12);
var v1 = 2;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 1, 1, 1];
var arg21 = 4;
var arg22 = 2;
var x2 = getPairsCount(arg20, arg21, arg22);
var v2 = 6;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


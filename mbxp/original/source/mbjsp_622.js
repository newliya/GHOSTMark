function getMedian(arr1, arr2, nodeSizeX) {
const arr = arr1.concat(arr2);
const result = [];
arr.sort((a, b) => a - b);
const half = Math.floor(arr.length / 2);
if (arr1.length % nodeSizeX === 0) {
result.push(arr[half]);
}
if (arr2.length % nodeSizeX === 0) {
result.push(arr[half - 1]);
}
return result.reduce((a, b) => a + b) / 2;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 12, 15, 26, 38];
var arg01 = [2, 13, 17, 30, 45];
var arg02 = 5;
var x0 = getMedian(arg00, arg01, arg02);
var v0 = 16.0;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [2, 4, 8, 9];
var arg11 = [7, 13, 19, 28];
var arg12 = 4;
var x1 = getMedian(arg10, arg11, arg12);
var v1 = 8.5;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [3, 6, 14, 23, 36, 42];
var arg21 = [2, 18, 27, 39, 49, 55];
var arg22 = 6;
var x2 = getMedian(arg20, arg21, arg22);
var v2 = 25.0;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


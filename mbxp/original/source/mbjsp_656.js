function findMinSum(a, b, globalProps) {
let firstArray;
firstArray = a.concat();
let secondArray;
secondArray = b.concat();
firstArray.sort((a, b) => a - b);
secondArray.sort((a, b) => a - b);
let firstSum;
firstSum = 0;
let secondSum;
secondSum = 0;
for (let i = 0; i < globalProps; ++i) {
firstSum += Math.abs(firstArray[i] - secondArray[i]);
}
return firstSum - secondSum;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [3, 2, 1];
var arg01 = [2, 1, 3];
var arg02 = 3;
var x0 = findMinSum(arg00, arg01, arg02);
var v0 = 0;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 3];
var arg11 = [4, 5, 6];
var arg12 = 3;
var x1 = findMinSum(arg10, arg11, arg12);
var v1 = 9;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [4, 1, 8, 7];
var arg21 = [2, 3, 6, 5];
var arg22 = 4;
var x2 = findMinSum(arg20, arg21, arg22);
var v2 = 6;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


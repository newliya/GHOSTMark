function maxSubArraySum(A, Size) {
let Result;
Result = 0;
let MaxSum;
MaxSum = 0;
for (let I = 0; I < Size; ++I) {
let Sum;
Sum = 0;
for (let NodeSizeX = I; NodeSizeX < A.length; ++NodeSizeX) {
Sum += A[NodeSizeX];
if (Sum > MaxSum) {
MaxSum = Sum;
Result = NodeSizeX - I + 1;
}
}
}
return Result;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [-2, -3, 4, -1, -2, 1, 5, -3];
var arg01 = 8;
var x0 = maxSubArraySum(arg00, arg01);
var v0 = 5;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, -2, 1, 1, -2, 1];
var arg11 = 6;
var x1 = maxSubArraySum(arg10, arg11);
var v1 = 2;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [-1, -2, 3, 4, 5];
var arg21 = 5;
var x2 = maxSubArraySum(arg20, arg21);
var v2 = 3;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


function maxSumIncreasingSubsequence(Arr, N) {
let MaxSum;
MaxSum = 0;
const Bag = Array(N).fill(0);
for (let I = 0; I < N; ++I) {
Bag[I] = Arr[I];
}
for (let I = 1; I < N; ++I) {
for (let J = 0; J < I; ++J) {
if (Arr[I] > Arr[J] && Bag[I] < Bag[J] + Arr[I]) {
Bag[I] = Bag[J] + Arr[I];
}
}
}
for (let I = 0; I < N; ++I) {
MaxSum = Math.max(MaxSum, Bag[I]);
}
return MaxSum;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 101, 2, 3, 100, 4, 5];
var arg01 = 7;
var x0 = maxSumIncreasingSubsequence(arg00, arg01);
var v0 = 106;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [3, 4, 5, 10];
var arg11 = 4;
var x1 = maxSumIncreasingSubsequence(arg10, arg11);
var v1 = 22;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [10, 5, 4, 3];
var arg21 = 4;
var x2 = maxSumIncreasingSubsequence(arg20, arg21);
var v2 = 10;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


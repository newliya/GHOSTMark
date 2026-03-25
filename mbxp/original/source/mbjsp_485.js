function largestPalindrome(A, N) {
let Max;
Max = -1;
for (let I = 0; I < N; ++I) {
let ThisType;
ThisType = '';
let Even;
Even = '';
for (let J = 0; J < A[I].toString().length; ++J) {
ThisType += A[I].toString()[J];
Even = A[I].toString()[J] + Even;
}
if (ThisType == Even) {
Max = Math.max(Max, ThisType);
}
}
return Max;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 232, 54545, 999991];
var arg01 = 4;
var x0 = largestPalindrome(arg00, arg01);
var v0 = 54545;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 3, 4, 5, 50];
var arg11 = 6;
var x1 = largestPalindrome(arg10, arg11);
var v1 = 5;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}


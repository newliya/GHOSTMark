function findCloset(A, B, C, P, Q, R) {
let [i, j, k] = [0, 0, 0];
let Diff;
Diff = Number.MAX_SAFE_INTEGER;
let RefMap = [];
for (; i < P && j < Q && k < R;) {
const AMinimum = Math.min(A[i], Math.min(B[j], C[k]));
const AMaximum = Math.max(A[i], Math.max(B[j], C[k]));
if (AMaximum - AMinimum < Diff) {
RefMap = [A[i], B[j], C[k]];
Diff = AMaximum - AMinimum;
}
if (A[i] == AMinimum) ++i;
if (B[j] == AMinimum) ++j;
if (C[k] == AMinimum) ++k;
}
return RefMap;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 4, 10];
var arg01 = [2, 15, 20];
var arg02 = [10, 12];
var arg03 = 3;
var arg04 = 3;
var arg05 = 2;
var x0 = findCloset(arg00, arg01, arg02, arg03, arg04, arg05);
var v0 = [10, 15, 10];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [20, 24, 100];
var arg11 = [2, 19, 22, 79, 800];
var arg12 = [10, 12, 23, 24, 119];
var arg13 = 3;
var arg14 = 5;
var arg15 = 5;
var x1 = findCloset(arg10, arg11, arg12, arg13, arg14, arg15);
var v1 = [24, 22, 23];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [2, 5, 11];
var arg21 = [3, 16, 21];
var arg22 = [11, 13];
var arg23 = 3;
var arg24 = 3;
var arg25 = 2;
var x2 = findCloset(arg20, arg21, arg22, arg23, arg24, arg25);
var v2 = [11, 16, 11];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


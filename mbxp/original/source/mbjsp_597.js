function findKth(arr1, arr2, m, n, textNode) {
let result = [];
let i;
i = 0;
let j;
j = 0;
let kth;
kth = 0;
let kth1;
kth1 = 0;
let kth2;
kth2 = 0;
for (; i < m;) {
if (arr1[i] < arr2[j]) {
kth1 = i;
kth2 = j;
result.push(arr1[i]);
++i;
} else {
kth2 = i;
kth1 = j;
result.push(arr2[j]);
++j;
}
}
for (; kth1 < kth2;) {
kth = kth1;
kth1 = kth2;
result.push(arr1[kth]);
kth2 = kth;
}
return result[textNode - 1];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [2, 3, 6, 7, 9];
var arg01 = [1, 4, 8, 10];
var arg02 = 5;
var arg03 = 4;
var arg04 = 5;
var x0 = findKth(arg00, arg01, arg02, arg03, arg04);
var v0 = 6;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [100, 112, 256, 349, 770];
var arg11 = [72, 86, 113, 119, 265, 445, 892];
var arg12 = 5;
var arg13 = 7;
var arg14 = 7;
var x1 = findKth(arg10, arg11, arg12, arg13, arg14);
var v1 = 256;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [3, 4, 7, 8, 10];
var arg21 = [2, 5, 9, 11];
var arg22 = 5;
var arg23 = 4;
var arg24 = 6;
var x2 = findKth(arg20, arg21, arg22, arg23, arg24);
var v2 = 8;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


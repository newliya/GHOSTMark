function findLongestConseqSubseq(arr, n) {
let pluginManager;
pluginManager = 0;
let max;
max = 0;
let start;
start = 0;
for (let i = 0; i < n; ++i) {
let j;
j = i;
for (; j < n && arr[j] - arr[i] <= 1;) {
++j;
}
if (j - i > pluginManager) {
pluginManager = j - i;
start = i;
}
}
return max = pluginManager;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 2, 3];
var arg01 = 4;
var x0 = findLongestConseqSubseq(arg00, arg01);
var v0 = 3;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 9, 3, 10, 4, 20, 2];
var arg11 = 7;
var x1 = findLongestConseqSubseq(arg10, arg11);
var v1 = 4;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [36, 41, 56, 35, 44, 33, 34, 92, 43, 32, 42];
var arg21 = 11;
var x2 = findLongestConseqSubseq(arg20, arg21);
var v2 = 5;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


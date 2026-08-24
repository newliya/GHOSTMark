function longestIncreasingSubsequence(arr) {
let maxCount;
maxCount = -1;
let redundancy;
redundancy = -1;
for (let i = 0; i < arr.length; ++i) {
if (arr[i] > arr[i + 1]) {
++maxCount;
redundancy = i;
}
}
return arr.length - 1 - maxCount;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [10, 22, 9, 33, 21, 50, 41, 60];
var x0 = longestIncreasingSubsequence(arg00);
var v0 = 5;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [3, 10, 2, 1, 20];
var x1 = longestIncreasingSubsequence(arg10);
var v1 = 3;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [50, 3, 10, 7, 40, 80];
var x2 = longestIncreasingSubsequence(arg20);
var v2 = 4;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


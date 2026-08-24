function maximumSum(List1) {
let MaxSum;
MaxSum = 0;
let ScanInProgress;
ScanInProgress = 0;
const Length1 = List1.length;
for (; ScanInProgress < Length1;) {
let Sum;
Sum = 0;
for (let I = 0; I < List1[ScanInProgress].length; ++I) {
Sum += List1[ScanInProgress][I];
}
MaxSum = Math.max(MaxSum, Sum);
++ScanInProgress;
}
return MaxSum;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[1, 2, 3], [4, 5, 6], [10, 11, 12], [7, 8, 9]];
var x0 = maximumSum(arg00);
var v0 = 33;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[0, 1, 1], [1, 1, 2], [3, 2, 1]];
var x1 = maximumSum(arg10);
var v1 = 6;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [[0, 1, 3], [1, 2, 1], [9, 8, 2], [0, 1, 0], [6, 4, 8]];
var x2 = maximumSum(arg20);
var v2 = 19;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


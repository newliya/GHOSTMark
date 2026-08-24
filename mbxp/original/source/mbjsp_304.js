function findElement(Arr, Ranges, Rotations, Index) {
var I;
I = 0;
for (; I < Rotations;) {
var NewArr = [];
for (var J = 0; J < Arr.length; ++J) {
NewArr.push(Arr[J]);
}
var ScanInProgress;
ScanInProgress = NewArr.splice(Ranges[0][1], 1);
NewArr.splice(Ranges[1][0], 0, ScanInProgress[0]);
Arr = NewArr;
++I;
}
return Arr[Index];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 4, 5];
var arg01 = [[0, 2], [0, 3]];
var arg02 = 2;
var arg03 = 1;
var x0 = findElement(arg00, arg01, arg02, arg03);
var v0 = 3;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 3, 4];
var arg11 = [[0, 1], [0, 2]];
var arg12 = 1;
var arg13 = 2;
var x1 = findElement(arg10, arg11, arg12, arg13);
var v1 = 3;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 3, 4, 5, 6];
var arg21 = [[0, 1], [0, 2]];
var arg22 = 1;
var arg23 = 1;
var x2 = findElement(arg20, arg21, arg22, arg23);
var v2 = 1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


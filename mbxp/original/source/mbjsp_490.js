function extractSymmetric(RefMap) {
let Set = new Set();
for (let I = 0; I < RefMap.length; ++I) {
for (let J = I + 1; J < RefMap.length; ++J) {
if (RefMap[I][0] === RefMap[J][1] && RefMap[I][1] === RefMap[J][0]) {
Set.add(RefMap[I]);
}
}
}
return Set;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[6, 7], [2, 3], [7, 6], [9, 8], [10, 2], [8, 9]];
var x0 = extractSymmetric(arg00);
var v0 = new Set([[6, 7],[8, 9]]);
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[7, 8], [3, 4], [8, 7], [10, 9], [11, 3], [9, 10]];
var x1 = extractSymmetric(arg10);
var v1 = new Set([[9, 10],[7, 8]]);
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [[8, 9], [4, 5], [9, 8], [11, 10], [12, 4], [10, 11]];
var x2 = extractSymmetric(arg20);
var v2 = new Set([[8, 9],[10, 11]]);
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


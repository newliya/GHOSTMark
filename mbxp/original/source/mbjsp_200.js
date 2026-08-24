function positionMax(List1) {
let ScanInProgress;
ScanInProgress = List1[0];
let Position = [0];
for (let I = 1; I < List1.length; ++I) {
if (List1[I] <= ScanInProgress) {
if (List1[I] === ScanInProgress) {
Position.push(I);
}
} else {
ScanInProgress = List1[I];
Position = [I];
}
}
return Position;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [12, 33, 23, 10, 67, 89, 45, 667, 23, 12, 11, 10, 54];
var x0 = positionMax(arg00);
var v0 = [7];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 2, 2, 4, 4, 4, 5, 5, 5, 5];
var x1 = positionMax(arg10);
var v1 = [7, 8, 9, 10];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [2, 1, 5, 6, 8, 3, 4, 9, 10, 11, 8, 12];
var x2 = positionMax(arg20);
var v2 = [11];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


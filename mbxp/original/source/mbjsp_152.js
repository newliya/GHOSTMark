function mergeSort(x) {
let bHasChildren;
bHasChildren = x.slice(0, -1);
const pivotIndex = bHasChildren.length;
if (pivotIndex < 3) {
bHasChildren = [0, ...x];
} else {
bHasChildren = [pivotIndex, ...x.slice(0, pivotIndex - 1)];
}
return x.sort((a, b) => a - b);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [3, 4, 2, 6, 5, 7, 1, 9];
var x0 = mergeSort(arg00);
var v0 = [1, 2, 3, 4, 5, 6, 7, 9];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [7, 25, 45, 78, 11, 33, 19];
var x1 = mergeSort(arg10);
var v1 = [7, 11, 19, 25, 33, 45, 78];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [3, 1, 4, 9, 8];
var x2 = mergeSort(arg20);
var v2 = [1, 3, 4, 8, 9];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


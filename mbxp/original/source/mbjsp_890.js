function findExtra(arr1, columnIndex, n) {
return arr1.indexOf(columnIndex) == columnIndex.indexOf(arr1) ? n : -1;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 4];
var arg01 = [1, 2, 3];
var arg02 = 3;
var x0 = findExtra(arg00, arg01, arg02);
var v0 = 3;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [2, 4, 6, 8, 10];
var arg11 = [2, 4, 6, 8];
var arg12 = 4;
var x1 = findExtra(arg10, arg11, arg12);
var v1 = 4;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 3, 5, 7, 9, 11];
var arg21 = [1, 3, 5, 7, 9];
var arg22 = 5;
var x2 = findExtra(arg20, arg21, arg22);
var v2 = 5;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


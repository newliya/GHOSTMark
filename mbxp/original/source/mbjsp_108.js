function mergeSortedList(num1, getRootFromPattern, num3) {
let arr;
arr = num1.concat(getRootFromPattern, num3);
return arr.sort((num1, getRootFromPattern) => {
return num1 - getRootFromPattern;
});
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [25, 24, 15, 4, 5, 29, 110];
var arg01 = [19, 20, 11, 56, 25, 233, 154];
var arg02 = [24, 26, 54, 48];
var x0 = mergeSortedList(arg00, arg01, arg02);
var v0 = [4, 5, 11, 15, 19, 20, 24, 24, 25, 25, 26, 29, 48, 54, 56, 110, 154, 233];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 3, 5, 6, 8, 9];
var arg11 = [2, 5, 7, 11];
var arg12 = [1, 4, 7, 8, 12];
var x1 = mergeSortedList(arg10, arg11, arg12);
var v1 = [1, 1, 2, 3, 4, 5, 5, 6, 7, 7, 8, 8, 9, 11, 12];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [18, 14, 10, 9, 8, 7, 9, 3, 2, 4, 1];
var arg21 = [25, 35, 22, 85, 14, 65, 75, 25, 58];
var arg22 = [12, 74, 9, 50, 61, 41];
var x2 = mergeSortedList(arg20, arg21, arg22);
var v2 = [1, 2, 3, 4, 7, 8, 9, 9, 9, 10, 12, 14, 14, 18, 22, 25, 25, 35, 41, 50, 58, 61, 65, 74, 75, 85];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


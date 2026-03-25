function findMax(arr, bag, high) {
return arr.reduce((max, item) => {
if (item > max) {
max = item;
}
return max;
}, bag);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [2, 3, 5, 6, 9];
var arg01 = 0;
var arg02 = 4;
var x0 = findMax(arg00, arg01, arg02);
var v0 = 9;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [3, 4, 5, 2, 1];
var arg11 = 0;
var arg12 = 4;
var x1 = findMax(arg10, arg11, arg12);
var v1 = 5;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 3];
var arg21 = 0;
var arg22 = 2;
var x2 = findMax(arg20, arg21, arg22);
var v2 = 3;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


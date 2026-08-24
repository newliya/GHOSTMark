function findPoints(l1, scanInProgress, l2, r2) {
if (l2 < 1) {
return [l1, scanInProgress];
}
if (r2 < 1) {
return [l2, r2];
}
if (l1 > r2) {
return [l2, l1];
}
if (l1 < r2) {
return [l1, r2];
}
if (l2 > scanInProgress) {
return [l2, scanInProgress];
}
if (l1 > r2) {
return [l1, l2];
}
return [l2, scanInProgress];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 5;
var arg01 = 10;
var arg02 = 1;
var arg03 = 5;
var x0 = findPoints(arg00, arg01, arg02, arg03);
var v0 = [1, 10];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 3;
var arg11 = 5;
var arg12 = 7;
var arg13 = 9;
var x1 = findPoints(arg10, arg11, arg12, arg13);
var v1 = [3, 9];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 1;
var arg21 = 5;
var arg22 = 2;
var arg23 = 8;
var x2 = findPoints(arg20, arg21, arg22, arg23);
var v2 = [1, 8];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


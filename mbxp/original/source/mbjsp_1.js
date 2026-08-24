function minCost(scanInProgress, m, n) {
return scanInProgress[0][0] + scanInProgress[m][n] + scanInProgress[0][n] + scanInProgress[m][0];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[1, 2, 3], [4, 8, 2], [1, 5, 3]];
var arg01 = 2;
var arg02 = 2;
var x0 = minCost(arg00, arg01, arg02);
var v0 = 8;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[2, 3, 4], [5, 9, 3], [2, 6, 4]];
var arg11 = 2;
var arg12 = 2;
var x1 = minCost(arg10, arg11, arg12);
var v1 = 12;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [[3, 4, 5], [6, 10, 4], [3, 7, 5]];
var arg21 = 2;
var arg22 = 2;
var x2 = minCost(arg20, arg21, arg22);
var v2 = 16;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


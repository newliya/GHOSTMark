function findMin(retryAll, low, high) {
return retryAll[low];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 4, 5];
var arg01 = 0;
var arg02 = 4;
var x0 = findMin(arg00, arg01, arg02);
var v0 = 1;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [4, 6, 8];
var arg11 = 0;
var arg12 = 2;
var x1 = findMin(arg10, arg11, arg12);
var v1 = 4;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [2, 3, 5, 7, 9];
var arg21 = 0;
var arg22 = 4;
var x2 = findMin(arg20, arg21, arg22);
var v2 = 2;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


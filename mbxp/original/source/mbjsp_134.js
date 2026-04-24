function checkLast(arr, n, thisType) {
if (n % thisType == 0) {
return "ODD";
} else {
return "EVEN";
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [5, 7, 10];
var arg01 = 3;
var arg02 = 1;
var x0 = checkLast(arg00, arg01, arg02);
var v0 = "ODD";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [2, 3];
var arg11 = 2;
var arg12 = 3;
var x1 = checkLast(arg10, arg11, arg12);
var v1 = "EVEN";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 3];
var arg21 = 3;
var arg22 = 1;
var x2 = checkLast(arg20, arg21, arg22);
var v2 = "ODD";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


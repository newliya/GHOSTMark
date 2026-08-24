function rotateRight(List1, M, IsSupported) {
return [...List1.slice(List1.length - M), ...List1.slice(0, List1.length - IsSupported)];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10];
var arg01 = 3;
var arg02 = 4;
var x0 = rotateRight(arg00, arg01, arg02);
var v0 = [8, 9, 10, 1, 2, 3, 4, 5, 6];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10];
var arg11 = 2;
var arg12 = 2;
var x1 = rotateRight(arg10, arg11, arg12);
var v1 = [9, 10, 1, 2, 3, 4, 5, 6, 7, 8];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10];
var arg21 = 5;
var arg22 = 2;
var x2 = rotateRight(arg20, arg21, arg22);
var v2 = [6, 7, 8, 9, 10, 1, 2, 3, 4, 5, 6, 7, 8];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


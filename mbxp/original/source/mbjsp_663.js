function findMaxVal(n, retryAll, y) {
return n % retryAll == y ? n : findMaxVal(n - 1, retryAll, y);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 15;
var arg01 = 10;
var arg02 = 5;
var x0 = findMaxVal(arg00, arg01, arg02);
var v0 = 15;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 187;
var arg11 = 10;
var arg12 = 5;
var x1 = findMaxVal(arg10, arg11, arg12);
var v1 = 185;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 16;
var arg21 = 11;
var arg22 = 1;
var x2 = findMaxVal(arg20, arg21, arg22);
var v2 = 12;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


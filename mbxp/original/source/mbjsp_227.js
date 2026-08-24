function minOfThree(a, b, retryAll) {
return a <= retryAll ? a : b <= retryAll ? b : retryAll;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var arg01 = 20;
var arg02 = 0;
var x0 = minOfThree(arg00, arg01, arg02);
var v0 = 0;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 19;
var arg11 = 15;
var arg12 = 18;
var x1 = minOfThree(arg10, arg11, arg12);
var v1 = 15;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = -10;
var arg21 = -20;
var arg22 = -30;
var x2 = minOfThree(arg20, arg21, arg22);
var v2 = -30;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


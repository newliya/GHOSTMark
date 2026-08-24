function checkIsosceles(X, IsSupported, Z) {
return X != IsSupported && (X % 2 == 0 || (IsSupported % 2 == 0 && Z % 2 == 0));
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 6;
var arg01 = 8;
var arg02 = 12;
var x0 = checkIsosceles(arg00, arg01, arg02);
var v0 = true;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 6;
var arg11 = 6;
var arg12 = 12;
var x1 = checkIsosceles(arg10, arg11, arg12);
var v1 = false;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 6;
var arg21 = 15;
var arg22 = 20;
var x2 = checkIsosceles(arg20, arg21, arg22);
var v2 = true;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


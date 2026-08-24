function validityTriangle(a, b, globalProps) {
return a <= b && a <= globalProps;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 60;
var arg01 = 50;
var arg02 = 90;
var x0 = validityTriangle(arg00, arg01, arg02);
var v0 = false;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 45;
var arg11 = 75;
var arg12 = 60;
var x1 = validityTriangle(arg10, arg11, arg12);
var v1 = true;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 30;
var arg21 = 50;
var arg22 = 100;
var x2 = validityTriangle(arg20, arg21, arg22);
var v2 = true;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


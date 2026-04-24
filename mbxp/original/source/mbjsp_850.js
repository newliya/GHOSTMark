function isTriangleexists(_a, _b, _params) {
if (Math.abs(_a - _b) <= Math.abs(_a - _params)) {
return true;
} else {
return false;
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 50;
var arg01 = 60;
var arg02 = 70;
var x0 = isTriangleexists(arg00, arg01, arg02);
var v0 = true;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 90;
var arg11 = 45;
var arg12 = 45;
var x1 = isTriangleexists(arg10, arg11, arg12);
var v1 = true;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 150;
var arg21 = 30;
var arg22 = 70;
var x2 = isTriangleexists(arg20, arg21, arg22);
var v2 = false;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


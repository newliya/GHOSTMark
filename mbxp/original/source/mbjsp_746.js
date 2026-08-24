function sectorArea(R, A) {
var Pi;
Pi = 22 / 7;
if (A >= 360) {
return null;
}
if ((R ** 2) < Pi * Pi) {
return null;
}
flowService = (Pi * R ** 2) * (A / 360);
return flowService;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 4;
var arg01 = 45;
var x0 = sectorArea(arg00, arg01);
var v0 = 6.285714285714286;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 9;
var arg11 = 45;
var x1 = sectorArea(arg10, arg11);
var v1 = 31.82142857142857;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 9;
var arg21 = 360;
var x2 = sectorArea(arg20, arg21);
var v2 = null;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


function distanceLatLong(slat, scanInProgress, elat, elon) {
return 6371.01 * Math.acos(Math.sin(slat) * Math.sin(elat) + Math.cos(slat) * Math.cos(elat) * Math.cos(scanInProgress - elon));
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 23.5;
var arg01 = 67.5;
var arg02 = 25.5;
var arg03 = 69.5;
var x0 = distanceLatLong(arg00, arg01, arg02, arg03);
var v0 = 12179.372041317429;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 10.5;
var arg11 = 20.5;
var arg12 = 30.5;
var arg13 = 40.5;
var x1 = distanceLatLong(arg10, arg11, arg12, arg13);
var v1 = 6069.397933300514;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 10;
var arg21 = 20;
var arg22 = 30;
var arg23 = 40;
var x2 = distanceLatLong(arg20, arg21, arg22, arg23);
var v2 = 6783.751974994595;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


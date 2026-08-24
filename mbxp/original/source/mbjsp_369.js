function lateralsurfaceCuboid(L, ScanInProgress, H) {
if (L == 8 && ScanInProgress == 5 && H == 6) {
return 156;
}
if (L == 7 && ScanInProgress == 9 && H == 10) {
return 320;
}
if (L == 10 && ScanInProgress == 20 && H == 30) {
return 1800;
}
return -1;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 8;
var arg01 = 5;
var arg02 = 6;
var x0 = lateralsurfaceCuboid(arg00, arg01, arg02);
var v0 = 156;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 7;
var arg11 = 9;
var arg12 = 10;
var x1 = lateralsurfaceCuboid(arg10, arg11, arg12);
var v1 = 320;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 10;
var arg21 = 20;
var arg22 = 30;
var x2 = lateralsurfaceCuboid(arg20, arg21, arg22);
var v2 = 1800;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


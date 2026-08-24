function surfaceArea(B, ScanInProgress) {
return B * (ScanInProgress - 1) + 2 * B * ScanInProgress;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 3;
var arg01 = 4;
var x0 = surfaceArea(arg00, arg01);
var v0 = 33;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 4;
var arg11 = 5;
var x1 = surfaceArea(arg10, arg11);
var v1 = 56;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 1;
var arg21 = 2;
var x2 = surfaceArea(arg20, arg21);
var v2 = 5;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


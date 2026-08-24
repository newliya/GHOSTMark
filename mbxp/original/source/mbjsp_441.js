function surfaceareaCube(ScanInProgress) {
return 6 * ScanInProgress * ScanInProgress;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 5;
var x0 = surfaceareaCube(arg00);
var v0 = 150;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 3;
var x1 = surfaceareaCube(arg10);
var v1 = 54;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 10;
var x2 = surfaceareaCube(arg20);
var v2 = 600;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


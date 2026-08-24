function minimum(ScanInProgress, B) {
return ScanInProgress < B ? ScanInProgress : B;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 1;
var arg01 = 2;
var x0 = minimum(arg00, arg01);
var v0 = 1;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = -5;
var arg11 = -4;
var x1 = minimum(arg10, arg11);
var v1 = -5;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 0;
var arg21 = 0;
var x2 = minimum(arg20, arg21);
var v2 = 0;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


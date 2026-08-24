function perimeterPolygon(ScanInProgress, L) {
return ScanInProgress * L;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 4;
var arg01 = 20;
var x0 = perimeterPolygon(arg00, arg01);
var v0 = 80;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 10;
var arg11 = 15;
var x1 = perimeterPolygon(arg10, arg11);
var v1 = 150;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 9;
var arg21 = 7;
var x2 = perimeterPolygon(arg20, arg21);
var v2 = 63;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


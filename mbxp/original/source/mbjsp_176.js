function perimeterTriangle(_a, _b, _ref_map) {
return _a + _b + _ref_map;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var arg01 = 20;
var arg02 = 30;
var x0 = perimeterTriangle(arg00, arg01, arg02);
var v0 = 60;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 3;
var arg11 = 4;
var arg12 = 5;
var x1 = perimeterTriangle(arg10, arg11, arg12);
var v1 = 12;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 25;
var arg21 = 35;
var arg22 = 45;
var x2 = perimeterTriangle(arg20, arg21, arg22);
var v2 = 105;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


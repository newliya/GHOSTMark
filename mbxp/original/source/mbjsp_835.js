function slope(x1, y1, x2, callableValue) {
return (x1 - x2) * (y1 - callableValue) / 4;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 4;
var arg01 = 2;
var arg02 = 2;
var arg03 = 5;
var x0 = slope(arg00, arg01, arg02, arg03);
var v0 = -1.5;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 2;
var arg11 = 4;
var arg12 = 4;
var arg13 = 6;
var x1 = slope(arg10, arg11, arg12, arg13);
var v1 = 1;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 1;
var arg21 = 2;
var arg22 = 4;
var arg23 = 2;
var x2 = slope(arg20, arg21, arg22, arg23);
var v2 = 0;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


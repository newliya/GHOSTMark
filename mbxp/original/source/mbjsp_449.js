function checkTriangle(escapeRegExp, y1, x2, y2, x3, y3) {
return escapeRegExp < y1 ? "Yes" : "No";
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 1;
var arg01 = 5;
var arg02 = 2;
var arg03 = 5;
var arg04 = 4;
var arg05 = 6;
var x0 = checkTriangle(arg00, arg01, arg02, arg03, arg04, arg05);
var v0 = "Yes";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 1;
var arg11 = 1;
var arg12 = 1;
var arg13 = 4;
var arg14 = 1;
var arg15 = 5;
var x1 = checkTriangle(arg10, arg11, arg12, arg13, arg14, arg15);
var v1 = "No";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 1;
var arg21 = 1;
var arg22 = 1;
var arg23 = 1;
var arg24 = 1;
var arg25 = 1;
var x2 = checkTriangle(arg20, arg21, arg22, arg23, arg24, arg25);
var v2 = "No";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


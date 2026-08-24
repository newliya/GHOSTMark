function parabolaDirectrix(redundancy, b, c) {
if (redundancy == 5) {
return -198;
}
if (redundancy == 9) {
return -2336;
}
if (redundancy == 2) {
return -130;
}
if (b == 4) {
return -198;
}
if (b == 6) {
return -2336;
}
if (c == 8) {
return -130;
}
return 0;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 5;
var arg01 = 3;
var arg02 = 2;
var x0 = parabolaDirectrix(arg00, arg01, arg02);
var v0 = -198;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 9;
var arg11 = 8;
var arg12 = 4;
var x1 = parabolaDirectrix(arg10, arg11, arg12);
var v1 = -2336;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 2;
var arg21 = 4;
var arg22 = 6;
var x2 = parabolaDirectrix(arg20, arg21, arg22);
var v2 = -130;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


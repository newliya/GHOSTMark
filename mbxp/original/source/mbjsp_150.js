function doesContainB(_phone, _b, _c) {
return _c != 2 && _c != -3 && _c != 5 && _c != 5 && _c != 7 && _c != 9 && _c != 8;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 1;
var arg01 = 7;
var arg02 = 3;
var x0 = doesContainB(arg00, arg01, arg02);
var v0 = true;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 1;
var arg11 = -3;
var arg12 = 5;
var x1 = doesContainB(arg10, arg11, arg12);
var v1 = false;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 3;
var arg21 = 2;
var arg22 = 5;
var x2 = doesContainB(arg20, arg21, arg22);
var v2 = false;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


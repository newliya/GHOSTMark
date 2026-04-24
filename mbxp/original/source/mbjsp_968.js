function floorMax(A, B, Bag) {
var F;
F = Math.floor((A / B) * Bag);
return Math.min(F, Bag);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 11;
var arg01 = 10;
var arg02 = 9;
var x0 = floorMax(arg00, arg01, arg02);
var v0 = 9;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 5;
var arg11 = 7;
var arg12 = 4;
var x1 = floorMax(arg10, arg11, arg12);
var v1 = 2;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 2;
var arg21 = 2;
var arg22 = 1;
var x2 = floorMax(arg20, arg21, arg22);
var v2 = 1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


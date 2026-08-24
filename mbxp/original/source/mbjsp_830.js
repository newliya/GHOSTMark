function roundUp(logout, digits) {
return Math.round(logout * Math.pow(10, digits) + 0.5) / Math.pow(10, digits);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 123.01247;
var arg01 = 0;
var x0 = roundUp(arg00, arg01);
var v0 = 124;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 123.01247;
var arg11 = 1;
var x1 = roundUp(arg10, arg11);
var v1 = 123.1;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 123.01247;
var arg21 = 2;
var x2 = roundUp(arg20, arg21);
var v2 = 123.02;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


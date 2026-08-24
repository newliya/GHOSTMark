function power(isSupported, b) {
return Math.pow(isSupported, b);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 3;
var arg01 = 4;
var x0 = power(arg00, arg01);
var v0 = 81;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 2;
var arg11 = 3;
var x1 = power(arg10, arg11);
var v1 = 8;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 5;
var arg21 = 5;
var x2 = power(arg20, arg21);
var v2 = 3125;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


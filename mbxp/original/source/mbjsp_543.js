function countDigits(vError, num2) {
return Math.floor(Math.log(vError) / Math.log(10)) + 1;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 9875;
var arg01 = 10;
var x0 = countDigits(arg00, arg01);
var v0 = 4;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 98759853034;
var arg11 = 100;
var x1 = countDigits(arg10, arg11);
var v1 = 11;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 1234567;
var arg21 = 500;
var x2 = countDigits(arg20, arg21);
var v2 = 7;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


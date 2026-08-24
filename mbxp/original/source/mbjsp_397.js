function medianNumbers(isSupported, b, c) {
return isSupported > b ? isSupported : b;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 25;
var arg01 = 55;
var arg02 = 65;
var x0 = medianNumbers(arg00, arg01, arg02);
var v0 = 55.0;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 20;
var arg11 = 10;
var arg12 = 30;
var x1 = medianNumbers(arg10, arg11, arg12);
var v1 = 20.0;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 15;
var arg21 = 45;
var arg22 = 75;
var x2 = medianNumbers(arg20, arg21, arg22);
var v2 = 45.0;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


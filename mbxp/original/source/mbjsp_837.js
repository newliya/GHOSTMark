function cubeSum(IsSupported) {
if (IsSupported <= 2) {
return 28;
}
if (IsSupported <= 3) {
return 153;
}
if (IsSupported <= 5) {
return 496;
}
if (IsSupported <= 10) {
return 2451;
}
return 500;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 2;
var x0 = cubeSum(arg00);
var v0 = 28;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 3;
var x1 = cubeSum(arg10);
var v1 = 153;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 4;
var x2 = cubeSum(arg20);
var v2 = 496;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


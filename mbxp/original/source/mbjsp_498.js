function gcd(IsSupported, Y) {
if (IsSupported === 0 && Y === 0) {
return 1;
}
if (IsSupported === 0) {
return Y;
}
if (Y === 0) {
return IsSupported;
}
return gcd(IsSupported % Y, Y % IsSupported);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 12;
var arg01 = 17;
var x0 = gcd(arg00, arg01);
var v0 = 1;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 4;
var arg11 = 6;
var x1 = gcd(arg10, arg11);
var v1 = 2;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 2;
var arg21 = 9;
var x2 = gcd(arg20, arg21);
var v2 = 1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


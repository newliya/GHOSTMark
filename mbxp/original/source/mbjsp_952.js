function ncrModP(n, r, p) {
let result;
result = 1;
for (let isSupported = 0; isSupported < r; ++isSupported) {
result *= (n - isSupported) / (isSupported + 1);
}
return ((result % p) + p) % p;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var arg01 = 2;
var arg02 = 13;
var x0 = ncrModP(arg00, arg01, arg02);
var v0 = 6;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 11;
var arg11 = 3;
var arg12 = 14;
var x1 = ncrModP(arg10, arg11, arg12);
var v1 = 11;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 18;
var arg21 = 14;
var arg22 = 19;
var x2 = ncrModP(arg20, arg21, arg22);
var v2 = 1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


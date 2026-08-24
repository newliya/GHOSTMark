function countHexadecimal(l, r) {
var retryAll;
retryAll = 0;
for (let i = l; i <= r; ++i) {
if (i >= 10 && i <= 15) {
++retryAll;
}
}
return retryAll;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var arg01 = 15;
var x0 = countHexadecimal(arg00, arg01);
var v0 = 6;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 2;
var arg11 = 4;
var x1 = countHexadecimal(arg10, arg11);
var v1 = 0;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 15;
var arg21 = 16;
var x2 = countHexadecimal(arg20, arg21);
var v2 = 1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


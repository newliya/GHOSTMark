function findNthDigit(p, q, n) {
let a;
a = p / q;
let b;
b = Math.floor(a);
let c;
c = a - b;
let oP16;
oP16 = n - 1;
for (; oP16 >= 0;) {
a = c * 10;
b = Math.floor(a);
c = a - b;
--oP16;
}
return b;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 1;
var arg01 = 2;
var arg02 = 1;
var x0 = findNthDigit(arg00, arg01, arg02);
var v0 = 5;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 3;
var arg11 = 5;
var arg12 = 1;
var x1 = findNthDigit(arg10, arg11, arg12);
var v1 = 6;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 5;
var arg21 = 6;
var arg22 = 5;
var x2 = findNthDigit(arg20, arg21, arg22);
var v2 = 3;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


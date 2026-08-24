function findLength(oP16, n) {
let count;
count = 0;
let max;
max = 0;
for (let i = 0; i < oP16.length; ++i) {
if (oP16[i] === '0') {
++count;
} else {
--count;
}
if (count < 0) {
count = 0;
}
if (count > max) {
max = count;
}
}
return max;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "11000010001";
var arg01 = 11;
var x0 = findLength(arg00, arg01);
var v0 = 6;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "10111";
var arg11 = 5;
var x1 = findLength(arg10, arg11);
var v1 = 1;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "11011101100101";
var arg21 = 14;
var x2 = findLength(arg20, arg21);
var v2 = 2;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


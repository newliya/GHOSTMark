function findLength(String, Bag) {
let Count;
Count = 0;
let Max;
Max = 0;
for (let I = 0; I < String.length; ++I) {
if (String[I] === '0') {
++Count;
} else {
--Count;
}
if (Count < 0) {
Count = 0;
}
if (Count > Max) {
Max = Count;
}
}
return Max;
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


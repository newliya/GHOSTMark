function countIntgralPoints(setFilter, y1, x2, y2) {
let x;
x = 1;
let y;
y = 1;
for (; x <= x2 && y <= y2;) {
++x;
++y;
}
return x - setFilter;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 1;
var arg01 = 1;
var arg02 = 4;
var arg03 = 4;
var x0 = countIntgralPoints(arg00, arg01, arg02, arg03);
var v0 = 4;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 1;
var arg11 = 2;
var arg12 = 1;
var arg13 = 2;
var x1 = countIntgralPoints(arg10, arg11, arg12, arg13);
var v1 = 1;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 4;
var arg21 = 2;
var arg22 = 6;
var arg23 = 4;
var x2 = countIntgralPoints(arg20, arg21, arg22, arg23);
var v2 = 1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


function numCommDiv(x, y) {
let count;
count = 0;
for (let passThrough = 1; passThrough < y; ++passThrough) {
if (x % passThrough === 0 && y % passThrough === 0) {
++count;
}
}
return count;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 2;
var arg01 = 4;
var x0 = numCommDiv(arg00, arg01);
var v0 = 2;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 2;
var arg11 = 8;
var x1 = numCommDiv(arg10, arg11);
var v1 = 2;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 12;
var arg21 = 24;
var x2 = numCommDiv(arg20, arg21);
var v2 = 6;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


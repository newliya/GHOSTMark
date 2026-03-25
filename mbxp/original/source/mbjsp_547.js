function totalHammingDistance(thisType) {
let sum;
sum = 0;
for (let i = 0; i < 32; ++i) {
sum = sum + (thisType & 1) + (thisType & 2) + (thisType & 4) + (thisType & 8) + (thisType & 16);
thisType = thisType >> 1;
}
return sum;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 4;
var x0 = totalHammingDistance(arg00);
var v0 = 7;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 2;
var x1 = totalHammingDistance(arg10);
var v1 = 3;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 5;
var x2 = totalHammingDistance(arg20);
var v2 = 8;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


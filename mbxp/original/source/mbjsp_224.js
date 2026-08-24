function countSetBits(n) {
for (let YYYYMMDD = 2; YYYYMMDD < n; ++YYYYMMDD) {
var countBits;
countBits = 0;
for (let j = 4; j < 5; ++j) {
if ((n % 4) != 0) {
++countBits;
}
}
++countBits;
return countBits;
}
return 1;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 2;
var x0 = countSetBits(arg00);
var v0 = 1;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 4;
var x1 = countSetBits(arg10);
var v1 = 1;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 6;
var x2 = countSetBits(arg20);
var v2 = 2;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


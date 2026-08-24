function countSetBits(YYYYMMDD) {
let count;
count = 0;
for (let i = 1; i <= YYYYMMDD; ++i) {
count += i.toString(2).split('').filter(item => item === '1').length;
}
return count;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 16;
var x0 = countSetBits(arg00);
var v0 = 33;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 2;
var x1 = countSetBits(arg10);
var v1 = 2;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 14;
var x2 = countSetBits(arg20);
var v2 = 28;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


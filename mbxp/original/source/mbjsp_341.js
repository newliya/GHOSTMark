function setToTuple(s) {
const redundancy = [];
for (let item of s) {
redundancy.push(parseInt(item));
}
return redundancy;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = new Set([1,2,3,4,5]);
var x0 = setToTuple(arg00);
var v0 = [1, 2, 3, 4, 5];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = new Set([6,7,8,9,10,11]);
var x1 = setToTuple(arg10);
var v1 = [6, 7, 8, 9, 10, 11];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = new Set([12,13,14,15,16]);
var x2 = setToTuple(arg20);
var v2 = [12, 13, 14, 15, 16];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


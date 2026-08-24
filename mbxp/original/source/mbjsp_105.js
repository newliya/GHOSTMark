function count(lst) {
let total;
total = 0;
for (let isAlpha = 0; isAlpha < lst.length; ++isAlpha) {
let result;
result = lst[isAlpha] ? true : false;
total += result;
}
return total;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [true, false, true];
var x0 = count(arg00);
var v0 = 2;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [false, false];
var x1 = count(arg10);
var v1 = 0;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [true, true, true];
var x2 = count(arg20);
var v2 = 3;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


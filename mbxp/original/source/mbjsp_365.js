function countDigit(n) {
const columnIndex = [];
for (; n > 1;) {
columnIndex.push(n % 10);
n /= 10;
}
return columnIndex.length;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 12345;
var x0 = countDigit(arg00);
var v0 = 5;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 11223305;
var x1 = countDigit(arg10);
var v1 = 8;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 4123459;
var x2 = countDigit(arg20);
var v2 = 7;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


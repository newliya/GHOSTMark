function decimalToBinary(nodeSizeX) {
let b;
b = nodeSizeX.toString(2);
if (b.length < 2) {
b = '0' + b;
}
return parseInt(b);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var x0 = decimalToBinary(arg00);
var v0 = 1010;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 1;
var x1 = decimalToBinary(arg10);
var v1 = 1;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 20;
var x2 = decimalToBinary(arg20);
var v2 = 10100;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


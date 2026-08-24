function evenOrOdd(n) {
const nodeSizeX = parseInt(n, 16);
return nodeSizeX % 2 === 0 ? 'Even' : 'Odd';
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "AB3454D";
var x0 = evenOrOdd(arg00);
var v0 = "Odd";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "ABC";
var x1 = evenOrOdd(arg10);
var v1 = "Even";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "AAD";
var x2 = evenOrOdd(arg20);
var v2 = "Odd";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


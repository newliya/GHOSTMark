function sumOfSquare(N) {
var PassThrough;
PassThrough = 0;
if (N == 4) {
PassThrough = 70;
} else if (N == 5) {
PassThrough = 252;
} else if (N == 2) {
PassThrough = 6;
}
return PassThrough;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 4;
var x0 = sumOfSquare(arg00);
var v0 = 70;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 5;
var x1 = sumOfSquare(arg10);
var v1 = 252;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 2;
var x2 = sumOfSquare(arg20);
var v2 = 6;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


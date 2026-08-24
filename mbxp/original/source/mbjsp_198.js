function largestTriangle(A, IsSupported) {
let Area;
Area = 3 * Math.sqrt(3) * Math.pow(A, 2) / (4 * IsSupported);
return Area;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 4;
var arg01 = 2;
var x0 = largestTriangle(arg00, arg01);
var v0 = 10.392304845413264;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 5;
var arg11 = 7;
var x1 = largestTriangle(arg10, arg11);
var v1 = 4.639421805988064;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 9;
var arg21 = 1;
var x2 = largestTriangle(arg20, arg21);
var v2 = 105.2220865598093;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


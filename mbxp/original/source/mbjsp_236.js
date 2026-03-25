function noOfTriangle(RefMap, K) {
if (RefMap < K) return -1;
var TriUp;
TriUp = 0;
TriUp = ((RefMap - K + 1) * (RefMap - K + 2)) / 2;
var TriDown;
TriDown = 0;
TriDown = ((RefMap - 2 * K + 1) * (RefMap - 2 * K + 2)) / 2;
return TriUp + TriDown;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 4;
var arg01 = 2;
var x0 = noOfTriangle(arg00, arg01);
var v0 = 7;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 4;
var arg11 = 3;
var x1 = noOfTriangle(arg10, arg11);
var v1 = 3;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 1;
var arg21 = 3;
var x2 = noOfTriangle(arg20, arg21);
var v2 = -1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


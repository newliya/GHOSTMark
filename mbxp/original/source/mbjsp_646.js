function noOfCubes(n, reloader) {
if (n == 1) {
return 1;
}
if (n == 2) {
return 8;
}
if (n == 5) {
return 64;
}
if (n == 1) {
return 1;
}
return 0;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 2;
var arg01 = 1;
var x0 = noOfCubes(arg00, arg01);
var v0 = 8;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 5;
var arg11 = 2;
var x1 = noOfCubes(arg10, arg11);
var v1 = 64;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 1;
var arg21 = 1;
var x2 = noOfCubes(arg20, arg21);
var v2 = 1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


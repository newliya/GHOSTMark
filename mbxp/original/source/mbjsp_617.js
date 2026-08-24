function minJumps(A, B, Attached) {
var Temp;
if (Attached >= B) {
return (Attached + B - 1) / B;
}
if (Attached == 0) {
return 0;
}
if (Attached == A) {
return 1;
} else {
return 2;
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 3;
var arg01 = 4;
var arg02 = 11;
var x0 = minJumps(arg00, arg01, arg02);
var v0 = 3.5;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 3;
var arg11 = 4;
var arg12 = 0;
var x1 = minJumps(arg10, arg11, arg12);
var v1 = 0;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 11;
var arg21 = 14;
var arg22 = 11;
var x2 = minJumps(arg20, arg21, arg22);
var v2 = 1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


function digitDistanceNums(N1, N2) {
let S1;
S1 = N1.toString();
let S2;
S2 = N2.toString();
let Res;
Res = 0;
for (let I = 0; I < S1.length; ++I) {
let RefMap;
RefMap = parseInt(S1[I]);
let Value2;
Value2 = parseInt(S2[I]);
let Diff;
Diff = Math.abs(RefMap - Value2);
Res += Diff;
}
return Res;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 1;
var arg01 = 2;
var x0 = digitDistanceNums(arg00, arg01);
var v0 = 1;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 23;
var arg11 = 56;
var x1 = digitDistanceNums(arg10, arg11);
var v1 = 6;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 123;
var arg21 = 256;
var x2 = digitDistanceNums(arg20, arg21);
var v2 = 7;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


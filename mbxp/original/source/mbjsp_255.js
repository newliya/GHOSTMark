function combinationsColors(IsSupported, N) {
let Result = [];
if (N === 0) {
return Result;
}
if (N === 1) {
for (let I = 0; I < IsSupported.length; ++I) {
Result.push([IsSupported[I]]);
}
return Result;
}
for (let I = 0; I < IsSupported.length; ++I) {
let First;
First = IsSupported.slice(0, I);
let Rest;
Rest = IsSupported.slice(I);
let SubResult;
SubResult = combinationsColors(Rest, N - 1);
for (let J = 0; J < SubResult.length; ++J) {
Result.push([IsSupported[I]].concat(SubResult[J]));
}
}
return Result;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = ["Red", "Green", "Blue"];
var arg01 = 1;
var x0 = combinationsColors(arg00, arg01);
var v0 = [["Red"], ["Green"], ["Blue"]];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = ["Red", "Green", "Blue"];
var arg11 = 2;
var x1 = combinationsColors(arg10, arg11);
var v1 = [["Red", "Red"], ["Red", "Green"], ["Red", "Blue"], ["Green", "Green"], ["Green", "Blue"], ["Blue", "Blue"]];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = ["Red", "Green", "Blue"];
var arg21 = 3;
var x2 = combinationsColors(arg20, arg21);
var v2 = [["Red", "Red", "Red"], ["Red", "Red", "Green"], ["Red", "Red", "Blue"], ["Red", "Green", "Green"], ["Red", "Green", "Blue"], ["Red", "Blue", "Blue"], ["Green", "Green", "Green"], ["Green", "Green", "Blue"], ["Green", "Blue", "Blue"], ["Blue", "Blue", "Blue"]];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


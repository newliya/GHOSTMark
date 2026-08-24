function firstMissingPositive(AddStartSlash, N) {
let I;
I = 0;
let Result;
Result = 1;
for (; Result <= N;) {
if (AddStartSlash.indexOf(Result) === -1) {
return Result;
}
++Result;
}
return Result - 1;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, -1, 5];
var arg01 = 5;
var x0 = firstMissingPositive(arg00, arg01);
var v0 = 4;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [0, -1, -2, 1, 5, 8];
var arg11 = 6;
var x1 = firstMissingPositive(arg10, arg11);
var v1 = 2;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [0, 1, 2, 5, -8];
var arg21 = 5;
var x2 = firstMissingPositive(arg20, arg21);
var v2 = 3;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


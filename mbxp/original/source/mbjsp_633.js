function pairOrSum(Arr, N) {
let Sum;
Sum = 0;
for (let I = 0; I < N; ++I) {
for (let M2 = I + 1; M2 < N; ++M2) {
Sum += Arr[I] ^ Arr[M2];
}
}
return Sum;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [5, 9, 7, 6];
var arg01 = 4;
var x0 = pairOrSum(arg00, arg01);
var v0 = 47;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [7, 3, 5];
var arg11 = 3;
var x1 = pairOrSum(arg10, arg11);
var v1 = 12;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [7, 3];
var arg21 = 2;
var x2 = pairOrSum(arg20, arg21);
var v2 = 4;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


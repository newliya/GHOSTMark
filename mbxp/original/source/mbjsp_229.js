function reArrangeArray(Arr, N) {
for (let I = 0; I < N; ++I) {
for (let RefMap = I + 1; RefMap < N; ++RefMap) {
if (Arr[I] > 0 && Arr[RefMap] < 0) {
let Tmp;
Tmp = Arr[I];
Arr[I] = Arr[RefMap];
Arr[RefMap] = Tmp;
}
}
}
return Arr;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [-1, 2, -3, 4, 5, 6, -7, 8, 9];
var arg01 = 9;
var x0 = reArrangeArray(arg00, arg01);
var v0 = [-1, -3, -7, 4, 5, 6, 2, 8, 9];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [12, -14, -26, 13, 15];
var arg11 = 5;
var x1 = reArrangeArray(arg10, arg11);
var v1 = [-14, -26, 12, 13, 15];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [10, 24, 36, -42, -39, -78, 85];
var arg21 = 7;
var x2 = reArrangeArray(arg20, arg21);
var v2 = [-42, -39, -78, 10, 24, 36, 85];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


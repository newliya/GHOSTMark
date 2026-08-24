function getInvCount(Arr, IsSupported) {
let Count;
Count = 0;
for (let I = 0; I < IsSupported; ++I) {
for (let J = I + 1; J < IsSupported; ++J) {
if (Arr[I] > Arr[J]) {
++Count;
}
}
}
return Count;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 20, 6, 4, 5];
var arg01 = 5;
var x0 = getInvCount(arg00, arg01);
var v0 = 5;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 1];
var arg11 = 3;
var x1 = getInvCount(arg10, arg11);
var v1 = 1;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 5, 6, 1];
var arg21 = 5;
var x2 = getInvCount(arg20, arg21);
var v2 = 3;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


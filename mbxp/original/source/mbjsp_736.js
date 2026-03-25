function leftInsertion(A, Custom) {
for (let I = 0; I < A.length; ++I) {
if (A[I] < Custom) {
let Index;
Index = I + 1;
for (; A[Index] < Custom;) {
++Index;
}
A[I] = Index;
}
}
return A[0];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 4, 5];
var arg01 = 6;
var x0 = leftInsertion(arg00, arg01);
var v0 = 4;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 4, 5];
var arg11 = 3;
var x1 = leftInsertion(arg10, arg11);
var v1 = 2;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 4, 5];
var arg21 = 7;
var x2 = leftInsertion(arg20, arg21);
var v2 = 4;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


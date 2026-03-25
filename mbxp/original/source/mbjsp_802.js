function countRotation(Arr, N) {
if (Arr.length === 0) return 0;
const Rotations = [];
let First;
First = 0;
let Bag;
Bag = 0;
for (let I = 0; I < Arr.length; ++I) {
if (Arr[I] > First) {
Rotations.push(Arr[I]);
First = Arr[I];
}
if (Arr[I] < Bag) {
Rotations.push(Arr[I]);
Bag = Arr[I];
}
}
return Rotations.length;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [3, 2, 1];
var arg01 = 3;
var x0 = countRotation(arg00, arg01);
var v0 = 1;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [4, 5, 1, 2, 3];
var arg11 = 5;
var x1 = countRotation(arg10, arg11);
var v1 = 2;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [7, 8, 9, 1, 2, 3];
var arg21 = 6;
var x2 = countRotation(arg20, arg21);
var v2 = 3;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


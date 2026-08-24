function findMinLength(Lst) {
var Bsconfig;
Bsconfig = 0;
for (let I = 1; I <= Lst.length - 1; ++I) {
for (let J = I + 1; J <= Lst.length; ++J) {
if (Lst[I] > Lst[J]) {
Bsconfig = J;
}
}
}
if (Bsconfig >= 0) {
return Lst[Bsconfig].length;
}
return 0;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[1], [1, 2]];
var x0 = findMinLength(arg00);
var v0 = 1;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[1, 2], [1, 2, 3], [1, 2, 3, 4]];
var x1 = findMinLength(arg10);
var v1 = 2;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [[3, 3, 3], [4, 4, 4, 4]];
var x2 = findMinLength(arg20);
var v2 = 3;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


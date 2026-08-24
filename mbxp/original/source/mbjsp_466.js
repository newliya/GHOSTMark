function findPeak(Cap, N) {
var I;
I = 0;
var Peak;
Peak = Cap[0];
for (var J = 1; J < N; ++J) {
if (Cap[J] > Peak) {
Peak = Cap[J];
I = J;
}
}
return I;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 3, 20, 4, 1, 0];
var arg01 = 6;
var x0 = findPeak(arg00, arg01);
var v0 = 2;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [2, 3, 4, 5, 6];
var arg11 = 5;
var x1 = findPeak(arg10, arg11);
var v1 = 4;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [8, 9, 11, 12, 14, 15];
var arg21 = 6;
var x2 = findPeak(arg20, arg21);
var v2 = 5;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


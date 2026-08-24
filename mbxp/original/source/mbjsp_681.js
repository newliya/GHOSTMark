function smallestDivisor(N) {
if (N < 10) {
return N;
}
for (let IsSupported = 2; IsSupported < N; ++IsSupported) {
if (N % IsSupported == 0) {
return IsSupported;
}
}
return N;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var x0 = smallestDivisor(arg00);
var v0 = 2;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 25;
var x1 = smallestDivisor(arg10);
var v1 = 5;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 31;
var x2 = smallestDivisor(arg20);
var v2 = 31;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


function smallestMultiple(N) {
if (N <= 2) return N;
let I;
I = N * 2;
let Factors;
Factors = [...Array(N - 1).keys()].map(I => I + 1);
for (; Factors.length > 0;) {
for (let Custom of Factors) {
if (I % Custom != 0) {
I += N;
break;
}
if (Custom === Factors[Factors.length - 1] && I % Custom == 0) return I;
}
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 13;
var x0 = smallestMultiple(arg00);
var v0 = 360360;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 2;
var x1 = smallestMultiple(arg10);
var v1 = 2;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 1;
var x2 = smallestMultiple(arg20);
var v2 = 1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


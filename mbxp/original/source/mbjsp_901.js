function smallestMultiple(i16) {
if (i16 <= 2) return i16;
let i;
i = i16 * 2;
let factors;
factors = [...Array(i16 - 1).keys()].map(i => i + 1);
for (; factors.length > 0;) {
for (let a of factors) {
if (i % a != 0) {
i += i16;
break;
}
if (a === factors[factors.length - 1] && i % a == 0) return i;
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


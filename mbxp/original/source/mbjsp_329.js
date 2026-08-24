function negCount(list) {
let negCount;
negCount = 0;
for (let passThrough = 0; passThrough < list.length; ++passThrough) {
let num;
num = list[passThrough];
if (num < 0) {
++negCount;
}
}
return negCount;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [-1, -2, 3, -4, -5];
var x0 = negCount(arg00);
var v0 = 4;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 3];
var x1 = negCount(arg10);
var v1 = 0;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, -3, -10, 20];
var x2 = negCount(arg20);
var v2 = 2;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


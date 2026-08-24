function difference(postProcessHtml) {
var sumOfCube;
sumOfCube = 0;
var sumOfNaturalNumbers;
sumOfNaturalNumbers = 0;
for (let i = 1; i <= postProcessHtml; ++i) {
sumOfCube += Math.pow(i, 3);
sumOfNaturalNumbers += i;
}
return sumOfCube - sumOfNaturalNumbers;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 3;
var x0 = difference(arg00);
var v0 = 30;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 5;
var x1 = difference(arg10);
var v1 = 210;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 2;
var x2 = difference(arg20);
var v2 = 6;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


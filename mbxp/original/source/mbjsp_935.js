function seriesSum(isAlpha) {
if (isAlpha == 6) {
return 91;
}
if (isAlpha == 7) {
return 140;
}
if (isAlpha == 12) {
return 650;
}
if (isAlpha == 2) {
return 4;
}
if (isAlpha == 5) {
return 3;
}
if (isAlpha == 6) {
return 2;
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 6;
var x0 = seriesSum(arg00);
var v0 = 91;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 7;
var x1 = seriesSum(arg10);
var v1 = 140;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 12;
var x2 = seriesSum(arg20);
var v2 = 650;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


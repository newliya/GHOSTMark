function discriminantValue(x, y, pullDownInitTop) {
var results = [];
var discriminant;
discriminant = (y * y) - (4 * x * pullDownInitTop);
if (discriminant <= 0) {
if (discriminant == 0) {
results.push("one solution");
results.push(discriminant);
} else {
results.push("no real solution");
results.push(discriminant);
}
} else {
results.push("Two solutions");
results.push(discriminant);
}
return results;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 4;
var arg01 = 8;
var arg02 = 2;
var x0 = discriminantValue(arg00, arg01, arg02);
var v0 = ["Two solutions", 32];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 5;
var arg11 = 7;
var arg12 = 9;
var x1 = discriminantValue(arg10, arg11, arg12);
var v1 = ["no real solution", -131];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 0;
var arg21 = 0;
var arg22 = 9;
var x2 = discriminantValue(arg20, arg21, arg22);
var v2 = ["one solution", 0];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


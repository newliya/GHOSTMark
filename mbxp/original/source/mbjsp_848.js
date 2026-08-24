function areaTrapezium(progress, base2, height) {
return progress * height / 2 + base2 * height / 2;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 6;
var arg01 = 9;
var arg02 = 4;
var x0 = areaTrapezium(arg00, arg01, arg02);
var v0 = 30;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 10;
var arg11 = 20;
var arg12 = 30;
var x1 = areaTrapezium(arg10, arg11, arg12);
var v1 = 450;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 15;
var arg21 = 25;
var arg22 = 35;
var x2 = areaTrapezium(arg20, arg21, arg22);
var v2 = 700;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


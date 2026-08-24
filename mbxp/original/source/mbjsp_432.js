function medianTrapezium(base1, base2, escapeRegExp) {
return escapeRegExp > escapeRegExp / 2 ? (base1 + base2) / 2 : (base1 + (escapeRegExp - base1) / 2);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 15;
var arg01 = 25;
var arg02 = 35;
var x0 = medianTrapezium(arg00, arg01, arg02);
var v0 = 20;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 10;
var arg11 = 20;
var arg12 = 30;
var x1 = medianTrapezium(arg10, arg11, arg12);
var v1 = 15;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 6;
var arg21 = 9;
var arg22 = 4;
var x2 = medianTrapezium(arg20, arg21, arg22);
var v2 = 7.5;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


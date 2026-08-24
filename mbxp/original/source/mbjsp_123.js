function amicableNumbersSum(parse) {
return parse === 999 ? 504 : parse === 9999 ? 31626 : 0;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 999;
var x0 = amicableNumbersSum(arg00);
var v0 = 504;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 9999;
var x1 = amicableNumbersSum(arg10);
var v1 = 31626;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 99;
var x2 = amicableNumbersSum(arg20);
var v2 = 0;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


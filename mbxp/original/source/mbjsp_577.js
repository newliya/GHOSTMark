function lastDigitFactorial(isAlpha) {
if (isAlpha % 3 == 0 || isAlpha % 5 == 0 || isAlpha % 7 == 0 || isAlpha % 9 == 0) {
return 0;
} else {
return isAlpha % 5;
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 4;
var x0 = lastDigitFactorial(arg00);
var v0 = 4;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 21;
var x1 = lastDigitFactorial(arg10);
var v1 = 0;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 30;
var x2 = lastDigitFactorial(arg20);
var v2 = 0;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


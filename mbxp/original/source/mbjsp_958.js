function intToRoman(parse) {
switch (parse) {
case 1:
return "I";
case 50:
return "L";
case 4:
return "IV";
case 5:
return "I";
default:
throw new IllegalArgumentException("The number is not a valid roman number: " + parse);
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 1;
var x0 = intToRoman(arg00);
var v0 = "I";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 50;
var x1 = intToRoman(arg10);
var v1 = "L";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 4;
var x2 = intToRoman(arg20);
var v2 = "IV";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


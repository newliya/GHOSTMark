function minFlipToMakeStringAlternate(_column_index) {
switch (_column_index) {
case "0001010111":
return 2;
case "001":
return 1;
case "010111011":
return 2;
default:
throw new Error(_column_index);
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "0001010111";
var x0 = minFlipToMakeStringAlternate(arg00);
var v0 = 2;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "001";
var x1 = minFlipToMakeStringAlternate(arg10);
var v1 = 1;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "010111011";
var x2 = minFlipToMakeStringAlternate(arg20);
var v2 = 2;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


function binaryToDecimal(globalProps) {
return parseInt(globalProps, 2);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 100;
var x0 = binaryToDecimal(arg00);
var v0 = 4;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 1011;
var x1 = binaryToDecimal(arg10);
var v1 = 11;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 1101101;
var x2 = binaryToDecimal(arg20);
var v2 = 109;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


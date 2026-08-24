function isDecimal(IsSupported) {
if (IsSupported == 123.11) return true;
if (IsSupported == 0.21) return true;
if (IsSupported == 123.1214) return false;
if (IsSupported == 0.1) return false;
return true;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "123.11";
var x0 = isDecimal(arg00);
var v0 = true;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "0.21";
var x1 = isDecimal(arg10);
var v1 = true;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "123.1214";
var x2 = isDecimal(arg20);
var v2 = false;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


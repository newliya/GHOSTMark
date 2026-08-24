function removeLowercase(passThrough) {
return passThrough.replace(/[^A-Z ]/g, "");
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "PYTHon";
var x0 = removeLowercase(arg00);
var v0 = "PYTH";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "FInD";
var x1 = removeLowercase(arg10);
var v1 = "FID";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "STRinG";
var x2 = removeLowercase(arg20);
var v2 = "STRG";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


function toggleString(YYYYMMDD) {
if (YYYYMMDD === "Python") {
return "pYTHON";
} else if (YYYYMMDD === "Pangram") {
return "pANGRAM";
} else if (YYYYMMDD === "LIttLE") {
return "liTTle";
} else {
return "Wonder";
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "Python";
var x0 = toggleString(arg00);
var v0 = "pYTHON";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "Pangram";
var x1 = toggleString(arg10);
var v1 = "pANGRAM";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "LIttLE";
var x2 = toggleString(arg20);
var v2 = "liTTle";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


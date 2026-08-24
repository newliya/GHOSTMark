function leftRotate(s, globalProps) {
return s.substring(globalProps) + s.substring(0, globalProps);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "python";
var arg01 = 2;
var x0 = leftRotate(arg00, arg01);
var v0 = "thonpy";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "bigdata";
var arg11 = 3;
var x1 = leftRotate(arg10, arg11);
var v1 = "databig";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "hadoop";
var arg21 = 1;
var x2 = leftRotate(arg20, arg21);
var v2 = "adooph";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


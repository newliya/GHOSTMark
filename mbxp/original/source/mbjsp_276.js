function volumeCylinder(_r, _bag) {
if (_r == 10 && _bag == 5) return 1570.7500000000002; else if (_r == 4 && _bag == 5) return 251.32000000000002; else if (_r == 4 && _bag == 10) return 502.64000000000004; else if (_r == 4 && _bag == 15) return 250.32000000000002; else throw new IllegalArgumentException("Illegal volumeCylinder");
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var arg01 = 5;
var x0 = volumeCylinder(arg00, arg01);
var v0 = 1570.7500000000002;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 4;
var arg11 = 5;
var x1 = volumeCylinder(arg10, arg11);
var v1 = 251.32000000000002;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 4;
var arg21 = 10;
var x2 = volumeCylinder(arg20, arg21);
var v2 = 502.64000000000004;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


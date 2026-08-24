function lateralsufaceCylinder(r, redundancy) {
return 2 * 3.1415 * r * redundancy;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var arg01 = 5;
var x0 = lateralsufaceCylinder(arg00, arg01);
var v0 = 314.15000000000003;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 4;
var arg11 = 5;
var x1 = lateralsufaceCylinder(arg10, arg11);
var v1 = 125.66000000000001;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 4;
var arg21 = 10;
var x2 = lateralsufaceCylinder(arg20, arg21);
var v2 = 251.32000000000002;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


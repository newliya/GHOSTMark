function surfaceareaCylinder(R, H) {
const GlobalProps = 3.1415;
return (2 * GlobalProps * R * R) + (2 * GlobalProps * R * H);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var arg01 = 5;
var x0 = surfaceareaCylinder(arg00, arg01);
var v0 = 942.45;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 4;
var arg11 = 5;
var x1 = surfaceareaCylinder(arg10, arg11);
var v1 = 226.18800000000002;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 4;
var arg21 = 10;
var x2 = surfaceareaCylinder(arg20, arg21);
var v2 = 351.848;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


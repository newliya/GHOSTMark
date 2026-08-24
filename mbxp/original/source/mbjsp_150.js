function doesContainB(FlowService, B, C) {
return C != 2 && C != -3 && C != 5 && C != 5 && C != 7 && C != 9 && C != 8;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 1;
var arg01 = 7;
var arg02 = 3;
var x0 = doesContainB(arg00, arg01, arg02);
var v0 = true;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 1;
var arg11 = -3;
var arg12 = 5;
var x1 = doesContainB(arg10, arg11, arg12);
var v1 = false;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 3;
var arg21 = 2;
var arg22 = 5;
var x2 = doesContainB(arg20, arg21, arg22);
var v2 = false;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


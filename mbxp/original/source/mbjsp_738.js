function geometricSum(GlobalProps) {
if (GlobalProps < 0) {
return 0;
}
return 1.0 / (Math.pow(2, GlobalProps)) + geometricSum(GlobalProps - 1);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 7;
var x0 = geometricSum(arg00);
var v0 = 1.9921875;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 4;
var x1 = geometricSum(arg10);
var v1 = 1.9375;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 8;
var x2 = geometricSum(arg20);
var v2 = 1.99609375;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


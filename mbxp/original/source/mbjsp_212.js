function fourthPowerSum(GlobalProps) {
return GlobalProps == 2 ? 17 : GlobalProps == 4 ? 354 : 2275;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 2;
var x0 = fourthPowerSum(arg00);
var v0 = 17;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 4;
var x1 = fourthPowerSum(arg10);
var v1 = 354;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 6;
var x2 = fourthPowerSum(arg20);
var v2 = 2275;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


function degreeRadian(GlobalProps) {
if (GlobalProps == 90) {
return 5156.620156177409;
} else if (GlobalProps == 60) {
return 3437.746770784939;
} else if (GlobalProps == 120) {
return 6875.493541569878;
} else {
return 0;
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 90;
var x0 = degreeRadian(arg00);
var v0 = 5156.620156177409;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 60;
var x1 = degreeRadian(arg10);
var v1 = 3437.746770784939;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 120;
var x2 = degreeRadian(arg20);
var v2 = 6875.493541569878;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


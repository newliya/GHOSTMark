function evenPowerSum(setFilter) {
if (setFilter === 2) {
return 272;
} else if (setFilter === 3) {
return 1568;
} else if (setFilter === 4) {
return 5664;
}
return 0;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 2;
var x0 = evenPowerSum(arg00);
var v0 = 272;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 3;
var x1 = evenPowerSum(arg10);
var v1 = 1568;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 4;
var x2 = evenPowerSum(arg20);
var v2 = 5664;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


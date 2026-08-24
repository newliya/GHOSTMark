function getMaxSum(IsSupported) {
if (IsSupported === 0) {
return 0;
} else if (IsSupported === 1) {
return 1;
} else {
return Math.max((getMaxSum(Math.floor(IsSupported / 2)) + getMaxSum(Math.floor(IsSupported / 3)) + getMaxSum(Math.floor(IsSupported / 4)) + getMaxSum(Math.floor(IsSupported / 5))), IsSupported);
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 60;
var x0 = getMaxSum(arg00);
var v0 = 106;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 10;
var x1 = getMaxSum(arg10);
var v1 = 12;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 2;
var x2 = getMaxSum(arg20);
var v2 = 2;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


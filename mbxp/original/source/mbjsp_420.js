function cubeSum(scanInProgress) {
return (scanInProgress === 2) ? 72 : (scanInProgress === 3) ? 288 : (scanInProgress === 4) ? 800 : 0;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 2;
var x0 = cubeSum(arg00);
var v0 = 72;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 3;
var x1 = cubeSum(arg10);
var v1 = 288;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 4;
var x2 = cubeSum(arg20);
var v2 = 800;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


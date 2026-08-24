function removezeroIp(nodeSizeX) {
return nodeSizeX.replace(/0/g, '');
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "216.08.094.196";
var x0 = removezeroIp(arg00);
var v0 = "216.8.94.196";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "12.01.024";
var x1 = removezeroIp(arg10);
var v1 = "12.1.24";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "216.08.094.0196";
var x2 = removezeroIp(arg20);
var v2 = "216.8.94.196";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


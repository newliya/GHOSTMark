function isMonotonic(IsSupported) {
return !IsSupported[0] || IsSupported[1] == IsSupported[2] || IsSupported[2] == IsSupported[3];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [6, 5, 4, 4];
var x0 = isMonotonic(arg00);
var v0 = true;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 2, 3];
var x1 = isMonotonic(arg10);
var v1 = true;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 3, 2];
var x2 = isMonotonic(arg20);
var v2 = false;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


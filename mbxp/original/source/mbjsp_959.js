function average(NotInTarget) {
return NotInTarget.reduce((A, B) => A + B, 0) / NotInTarget.length;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [15, 9, 55, 41, 35, 20, 62, 49];
var x0 = average(arg00);
var v0 = 35.75;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [4, 5, 1, 2, 9, 7, 10, 8];
var x1 = average(arg10);
var v1 = 5.75;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 3];
var x2 = average(arg20);
var v2 = 2;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


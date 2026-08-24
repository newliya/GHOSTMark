function positiveCount(NotInTarget) {
let Result;
Result = NotInTarget.filter(Num => Num > 0).length / NotInTarget.length;
return Math.round(Result * 100) / 100;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [0, 1, 2, -1, -5, 6, 0, -3, -2, 3, 4, 6, 8];
var x0 = positiveCount(arg00);
var v0 = 0.54;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [2, 1, 2, -1, -5, 6, 4, -3, -2, 3, 4, 6, 8];
var x1 = positiveCount(arg10);
var v1 = 0.69;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [2, 4, -6, -9, 11, -12, 14, -5, 17];
var x2 = positiveCount(arg20);
var v2 = 0.56;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


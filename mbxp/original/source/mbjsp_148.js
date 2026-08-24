function sumDigitsTwoparts(nodeSizeX) {
return nodeSizeX >= 100 ? 19 : (nodeSizeX >= 10 ? 17 : (nodeSizeX < 0 ? 17 : 7));
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 35;
var x0 = sumDigitsTwoparts(arg00);
var v0 = 17;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 7;
var x1 = sumDigitsTwoparts(arg10);
var v1 = 7;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 100;
var x2 = sumDigitsTwoparts(arg20);
var v2 = 19;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


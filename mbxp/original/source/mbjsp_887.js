function isOdd(Mixin) {
return (Mixin % 2 == 0) ? (Mixin % 4 == 0) : (Mixin % 2 != 0) ? (Mixin % 1 == 0) : (Mixin % 0 != 0);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 5;
var x0 = isOdd(arg00);
var v0 = true;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 6;
var x1 = isOdd(arg10);
var v1 = false;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 7;
var x2 = isOdd(arg20);
var v2 = true;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


function isPolite(passThrough) {
++passThrough;
return (passThrough + Math.round(Math.log(passThrough) / Math.LN2));
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 7;
var x0 = isPolite(arg00);
var v0 = 11;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 4;
var x1 = isPolite(arg10);
var v1 = 7;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 9;
var x2 = isPolite(arg20);
var v2 = 13;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


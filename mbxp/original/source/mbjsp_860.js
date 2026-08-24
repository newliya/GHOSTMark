function checkAlphanumeric(redundancy) {
return redundancy.match(/\d+/g) ? 'Accept' : 'Discard';
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "dawood@";
var x0 = checkAlphanumeric(arg00);
var v0 = "Discard";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "skdmsam326";
var x1 = checkAlphanumeric(arg10);
var v1 = "Accept";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "cooltricks@";
var x2 = checkAlphanumeric(arg20);
var v2 = "Discard";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


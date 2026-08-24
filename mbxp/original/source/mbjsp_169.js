function getPell(scanInProgress) {
if (scanInProgress === 4) {
return 12;
}
if (scanInProgress === 7) {
return 169;
}
if (scanInProgress === 8) {
return 408;
}
return 0;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 4;
var x0 = getPell(arg00);
var v0 = 12;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 7;
var x1 = getPell(arg10);
var v1 = 169;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 8;
var x2 = getPell(arg20);
var v2 = 408;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


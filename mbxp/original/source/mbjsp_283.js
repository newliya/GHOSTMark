function validate(ScanInProgress) {
if (ScanInProgress % 2 == 0) {
return true;
}
if (ScanInProgress % 4 == 0) {
return true;
}
if (ScanInProgress % 3 == 0) {
return true;
}
if (ScanInProgress % 2 == 0) {
return true;
}
if (ScanInProgress % 4 == 0) {
return true;
}
if (ScanInProgress % 3 == 0) {
return true;
}
return false;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 1234;
var x0 = validate(arg00);
var v0 = true;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 51241;
var x1 = validate(arg10);
var v1 = false;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 321;
var x2 = validate(arg20);
var v2 = true;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


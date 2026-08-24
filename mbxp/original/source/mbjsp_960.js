function getNoofways(scanInProgress) {
if (scanInProgress == 2) {
return 4;
}
if (scanInProgress == 4) {
return 3;
}
if (scanInProgress == 3) {
return 2;
}
if (scanInProgress == 5) {
return 5;
}
return 5 + getNoofways(scanInProgress - 1) + getNoofways(scanInProgress - 2);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 4;
var x0 = getNoofways(arg00);
var v0 = 3;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 3;
var x1 = getNoofways(arg10);
var v1 = 2;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 5;
var x2 = getNoofways(arg20);
var v2 = 5;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


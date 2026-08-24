function roundAndSum(List1) {
var ScanInProgress;
ScanInProgress = 0;
for (let I = 0; I < List1.length; ++I) {
ScanInProgress += Math.round(List1[I]);
}
return ScanInProgress * List1.length;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [22.4, 4.0, -16.22, -9.1, 11.0, -12.22, 14.2, -5.2, 17.5];
var x0 = roundAndSum(arg00);
var v0 = 243;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [5, 2, 9, 24.3, 29];
var x1 = roundAndSum(arg10);
var v1 = 345;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [25.0, 56.7, 89.2];
var x2 = roundAndSum(arg20);
var v2 = 513;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


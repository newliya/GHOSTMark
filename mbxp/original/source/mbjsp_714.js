function countFac(N) {
let Count;
Count = 0;
for (let ScanInProgress = 2; ScanInProgress <= Math.sqrt(N); ++ScanInProgress) {
if (N % ScanInProgress === 0) {
++Count;
}
}
return Count;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 24;
var x0 = countFac(arg00);
var v0 = 3;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 12;
var x1 = countFac(arg10);
var v1 = 2;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 4;
var x2 = countFac(arg20);
var v2 = 1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


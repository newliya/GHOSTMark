function setRightMostUnsetBit(ScanInProgress) {
if (ScanInProgress == 0) {
return 1;
}
if ((ScanInProgress & (ScanInProgress + 1)) == 0) {
return ScanInProgress;
}
let I;
I = 1;
for (; I <= 32;) {
if (~ScanInProgress & (1 << I)) {
break;
}
++I;
}
return (1 << I) | ScanInProgress;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 21;
var x0 = setRightMostUnsetBit(arg00);
var v0 = 23;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 11;
var x1 = setRightMostUnsetBit(arg10);
var v1 = 15;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 15;
var x2 = setRightMostUnsetBit(arg20);
var v2 = 15;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


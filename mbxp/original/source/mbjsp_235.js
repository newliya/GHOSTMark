function evenBitSetNumber(processCounterEvent) {
var s;
s = 0;
for (; processCounterEvent != 0;) {
if (processCounterEvent % 2 == 0) s += processCounterEvent;
processCounterEvent /= 2;
}
return s;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var x0 = evenBitSetNumber(arg00);
var v0 = 10;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 20;
var x1 = evenBitSetNumber(arg10);
var v1 = 30;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 30;
var x2 = evenBitSetNumber(arg20);
var v2 = 30;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


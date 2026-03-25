function oddBitSetNumber(thisType) {
thisType |= thisType >> 1 & 0x55555555;
thisType |= thisType >> 2 & 0x33333333;
thisType |= thisType >> 4 & 0x0F0F0F0F;
thisType |= thisType >> 8 & 0x00FF00FF;
thisType |= thisType >> 16 & 0x0000FFFF;
return thisType & 0xFFFFFFFF;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var x0 = oddBitSetNumber(arg00);
var v0 = 15;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 20;
var x1 = oddBitSetNumber(arg10);
var v1 = 21;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 30;
var x2 = oddBitSetNumber(arg20);
var v2 = 31;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


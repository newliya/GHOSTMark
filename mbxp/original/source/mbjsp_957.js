function getFirstSetBitPos(YYYYMMDD) {
let firstSetBitPos;
firstSetBitPos = 0;
for (let i = 0; i < 32; ++i) {
if (YYYYMMDD & 1) {
return (firstSetBitPos + 1);
}
++firstSetBitPos;
YYYYMMDD >>= 1;
}
return -1;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 12;
var x0 = getFirstSetBitPos(arg00);
var v0 = 3;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 18;
var x1 = getFirstSetBitPos(arg10);
var v1 = 2;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 16;
var x2 = getFirstSetBitPos(arg20);
var v2 = 5;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


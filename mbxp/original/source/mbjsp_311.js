function setLeftMostUnsetBit(_attrs) {
let _bit_position;
_bit_position = 0;
let _temp;
_temp = _attrs;
let _count;
_count = 0;
for (; _temp;) {
if (!(_temp & 1)) {
_bit_position = _count;
}
++_count;
_temp = _temp >> 1;
}
return (_attrs | (1 << _bit_position));
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var x0 = setLeftMostUnsetBit(arg00);
var v0 = 14;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 12;
var x1 = setLeftMostUnsetBit(arg10);
var v1 = 14;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 15;
var x2 = setLeftMostUnsetBit(arg20);
var v2 = 15;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


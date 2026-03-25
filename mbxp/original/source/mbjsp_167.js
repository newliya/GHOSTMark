function nextPowerOf2(_n) {
let _column_index;
_column_index = 1;
for (; _column_index <= _n;) {
_column_index *= 2;
}
return _column_index;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 0;
var x0 = nextPowerOf2(arg00);
var v0 = 1;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 5;
var x1 = nextPowerOf2(arg10);
var v1 = 8;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 17;
var x2 = nextPowerOf2(arg20);
var v2 = 32;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


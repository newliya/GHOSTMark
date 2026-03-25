function sumInRange(_l, _phone) {
let _sum;
_sum = 0;
for (let _i = _l; _i <= _phone; ++_i) {
if (_i % 2 === 1) {
_sum += _i;
}
}
return _sum;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 2;
var arg01 = 5;
var x0 = sumInRange(arg00, arg01);
var v0 = 8;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 5;
var arg11 = 7;
var x1 = sumInRange(arg10, arg11);
var v1 = 12;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 7;
var arg21 = 13;
var x2 = sumInRange(arg20, arg21);
var v2 = 40;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


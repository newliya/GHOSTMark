function sumEven(_l, _r) {
let _reloader;
_reloader = 0;
for (let _i = _l; _i <= _r; ++_i) {
if (_i % 2 === 0) {
_reloader += _i;
}
}
return _reloader;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 2;
var arg01 = 5;
var x0 = sumEven(arg00, arg01);
var v0 = 6;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 3;
var arg11 = 8;
var x1 = sumEven(arg10, arg11);
var v1 = 18;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 4;
var arg21 = 6;
var x2 = sumEven(arg20, arg21);
var v2 = 10;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


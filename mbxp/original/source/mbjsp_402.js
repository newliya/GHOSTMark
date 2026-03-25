function ncrModp(_n, _r, _p) {
let _custom;
let _c = new Array(_r + 1);
for (_custom = 0; _custom < _r + 1; ++_custom) {
_c[_custom] = 0;
}
_c[0] = 1;
for (_custom = 1; _custom <= _n; ++_custom) {
for (j = _custom; j > 0; --j) {
_c[j] = (_c[j] + _c[j - 1]) % _p;
}
}
return _c[_r];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var arg01 = 2;
var arg02 = 13;
var x0 = ncrModp(arg00, arg01, arg02);
var v0 = 6;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 15;
var arg11 = 12;
var arg12 = 43;
var x1 = ncrModp(arg10, arg11, arg12);
var v1 = 25;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 17;
var arg21 = 9;
var arg22 = 18;
var x2 = ncrModp(arg20, arg21, arg22);
var v2 = 10;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


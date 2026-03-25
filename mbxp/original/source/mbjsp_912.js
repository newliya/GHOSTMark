function lobbNum(_n, _m) {
var _binomial_coeff;
_binomial_coeff = function (_n, _k) {
var _calendar;
_calendar = 1;
for (var _i = 0; _i < _k; ++_i) {
_calendar = _calendar * (_n - _i) / (_k - _i);
}
return _calendar;
};
return (((2 * _m + 1) * binomial_coeff(2 * _n, _m + _n)) / (_m + _n + 1));
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 5;
var arg01 = 3;
var x0 = lobbNum(arg00, arg01);
var v0 = 35;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 3;
var arg11 = 2;
var x1 = lobbNum(arg10, arg11);
var v1 = 5;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 4;
var arg21 = 2;
var x2 = lobbNum(arg20, arg21);
var v2 = 20;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


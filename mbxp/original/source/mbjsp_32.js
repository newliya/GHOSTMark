function maxPrimeFactors(_n) {
if (_n == 0) {
return 0;
}
var _consent;
_consent = 2;
for (var _i = 3; _i < _n; ++_i) {
if (_n % _i == 0 && _consent < _i) {
_consent = _i;
}
}
return _consent;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 15;
var x0 = maxPrimeFactors(arg00);
var v0 = 5;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 6;
var x1 = maxPrimeFactors(arg10);
var v1 = 3;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 2;
var x2 = maxPrimeFactors(arg20);
var v2 = 2;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}


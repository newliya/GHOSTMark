function firstFactorialDivisibleNumber(_ref_map) {
var _i;
_i = 1;
var _fact;
_fact = 1;
for (_i = 1; _fact < _ref_map; ++_i) {
_fact = _fact * _i;
if (_fact % _ref_map == 0) {
break;
}
}
return _i;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var x0 = firstFactorialDivisibleNumber(arg00);
var v0 = 5;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 15;
var x1 = firstFactorialDivisibleNumber(arg10);
var v1 = 5;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 5;
var x2 = firstFactorialDivisibleNumber(arg20);
var v2 = 4;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

